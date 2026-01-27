package com.mathurakshi.apiaccessmanager.controller;

import com.mathurakshi.apiaccessmanager.dto.ApiResponse;
import com.mathurakshi.apiaccessmanager.entity.ClientApplication;
import com.mathurakshi.apiaccessmanager.entity.Policy;
import com.mathurakshi.apiaccessmanager.service.ApiUsageLogService;
import com.mathurakshi.apiaccessmanager.service.ClientApplicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/client")
public class ClientDataController {

    private final ClientApplicationService clientService;
    private final ApiUsageLogService logService;

    public ClientDataController(ClientApplicationService clientService,
                                ApiUsageLogService logService) {
        this.clientService = clientService;
        this.logService = logService;
    }

    // ---------------- Client Data ----------------
    @GetMapping("/data")
    public ResponseEntity<ApiResponse<String>> getData() {
        return ResponseEntity.ok(new ApiResponse<>(
                true,
                "Client data fetched successfully",
                "This is client data response!"
        ));
    }

    // ---------------- Assigned Policy ----------------
    @GetMapping("/policy")
    public ResponseEntity<ApiResponse<Object>> getAssignedPolicy(@RequestHeader("x-api-key") String apiKey) {
        ClientApplication client = clientService.getClientByApiKey(apiKey);
        if (client == null) return ResponseEntity.status(401)
                .body(new ApiResponse<>(false, "Invalid API Key", null));

        Policy policy = client.getPolicy();
        Map<String, Object> policyInfo = new HashMap<>();
        policyInfo.put("policyName", policy != null ? policy.getName() : null);
        policyInfo.put("allowedEndpoints", policy != null ? policy.getAllowedEndpoints() : null);
        policyInfo.put("totalRateLimit", policy != null ? policy.getRateLimit() : null);
        policyInfo.put("perEndpointLimits", policy != null ? policy.getEndpointRateLimits() : null);
        policyInfo.put("apiKey", client.getApiKey());

        return ResponseEntity.ok(new ApiResponse<>(true, "Policy info fetched", policyInfo));
    }

    // ---------------- Usage & Quota ----------------
    @GetMapping("/usage")
    public ResponseEntity<ApiResponse<Object>> getClientUsage(@RequestHeader("x-api-key") String apiKey) {
        ClientApplication client = clientService.getClientByApiKey(apiKey);
        if (client == null) return ResponseEntity.status(401)
                .body(new ApiResponse<>(false, "Invalid API Key", null));

        Policy policy = client.getPolicy();

        long totalRequests = logService.getRequestCountByClient(client.getId());
        long blockedRequests = logService.getBlockedCountByClient(client.getId());
        Map<String, Long> perEndpointUsage = logService.getRequestCountPerEndpoint(client.getId());

        int remainingQuota = policy != null
                ? Math.max(0, policy.getRateLimit() - (int) totalRequests)
                : 0;

        Map<String, Object> usage = new HashMap<>();
        usage.put("totalRequests", totalRequests);
        usage.put("blockedRequests", blockedRequests);
        usage.put("remainingQuota", remainingQuota);
        usage.put("perEndpointUsage", perEndpointUsage);

        return ResponseEntity.ok(new ApiResponse<>(true, "Usage info fetched", usage));
    }

    // ---------------- Daily Trends ----------------
    @GetMapping("/usage/trends")
    public ResponseEntity<ApiResponse<Object>> getClientDailyTrends(@RequestHeader("x-api-key") String apiKey) {
        ClientApplication client = clientService.getClientByApiKey(apiKey);
        if (client == null) return ResponseEntity.status(401)
                .body(new ApiResponse<>(false, "Invalid API Key", null));

        Map<String, Long> dailyCounts = logService.getDailyRequestCounts(client.getId());
        return ResponseEntity.ok(new ApiResponse<>(true, "Daily usage trends fetched", dailyCounts));
    }
}