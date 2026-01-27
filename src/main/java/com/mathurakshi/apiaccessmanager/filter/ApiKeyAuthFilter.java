package com.mathurakshi.apiaccessmanager.filter;

import com.mathurakshi.apiaccessmanager.entity.ApiUsageLog;
import com.mathurakshi.apiaccessmanager.entity.ClientApplication;
import com.mathurakshi.apiaccessmanager.entity.Policy;
import com.mathurakshi.apiaccessmanager.repository.ApiUsageLogRepository;
import com.mathurakshi.apiaccessmanager.repository.ClientApplicationRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Component
public class ApiKeyAuthFilter extends OncePerRequestFilter {

    private final ClientApplicationRepository clientRepo;
    private final ApiUsageLogRepository logRepo;

    // In-memory request counter: key = clientId, value = count in current window
    private final ConcurrentHashMap<String, AtomicInteger> requestCounts = new ConcurrentHashMap<>();
    private LocalDateTime windowStart = LocalDateTime.now();

    public ApiKeyAuthFilter(ClientApplicationRepository clientRepo, ApiUsageLogRepository logRepo) {
        this.clientRepo = clientRepo;
        this.logRepo = logRepo;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        String path = request.getRequestURI();

        // Skip API key check for admin endpoints (login, policy management, etc.)
        if (path.startsWith("/admin")) {
            filterChain.doFilter(request, response);
            return;
        }
        // Allow some client endpoints automatically for testing / viewing policy & usage
        boolean isClientEndpoint = path.startsWith("/client/data") ||
                path.startsWith("/client/policy") ||
                path.startsWith("/client/usage");


        String apiKey = request.getHeader("x-api-key"); // client sends API key in this header
        String endpoint = request.getRequestURI();

        if (apiKey == null || apiKey.isEmpty()) {
            logRequest(null, endpoint, "BLOCKED"); // client unknown
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("API key missing");
            return;
        }

        ClientApplication client = clientRepo.findByApiKey(apiKey).orElse(null);
        if (client == null) {
            logRequest(null, endpoint, "BLOCKED"); // client unknown
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Invalid API key");
            return;
        }

        Policy policy = client.getPolicy();

        if (policy == null || !policy.getActive()) {
            logRequest(client, endpoint, "BLOCKED");
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            response.getWriter().write("Client policy inactive");
            return;
        }


        if (!isClientEndpoint) {
            if (!policy.getAllowedEndpoints().contains(path)) {
                logRequest(client, path, "BLOCKED");
                response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                response.getWriter().write("Endpoint not allowed");
                return;
            }
        }



        int limit = policy.getEndpointRateLimits() != null && policy.getEndpointRateLimits().containsKey(endpoint)
                ? policy.getEndpointRateLimits().get(endpoint)
                : policy.getRateLimit();


        if (isRateLimitExceeded(client.getId(), endpoint, limit)) {
            logRequest(client, endpoint, "BLOCKED");
            response.setStatus(429);
            response.getWriter().write("Rate limit exceeded");
            return;
        }
        // Log ALLOWED request
        logRequest(client, endpoint, "ALLOWED");

        // Continue filter chain
        filterChain.doFilter(request, response);
    }

    private void logRequest(ClientApplication client, String endpoint, String status) {
        ApiUsageLog log = new ApiUsageLog();
        log.setClient(client);
        log.setEndpoint(endpoint);
        log.setTimestamp(LocalDateTime.now());
        log.setStatus(status);
        logRepo.save(log);
    }

    private synchronized boolean isRateLimitExceeded(Long clientId, String endpoint, int maxRequests) {
        LocalDateTime now = LocalDateTime.now();

        // reset window every minute
        if (now.isAfter(windowStart.plusMinutes(1))) {
            requestCounts.clear();
            windowStart = now;
        }

        String key = clientId + "_" + endpoint;
        requestCounts.putIfAbsent(key, new AtomicInteger(0));
        int currentCount = requestCounts.get(key).incrementAndGet();

        return currentCount > maxRequests;
    }



}