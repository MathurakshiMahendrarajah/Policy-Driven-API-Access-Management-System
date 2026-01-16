package com.mathurakshi.apiaccessmanager.dto;

import jakarta.validation.constraints.*;
import java.util.List;
import java.util.Map;

public class PolicyRequest {

    @NotBlank(message = "Policy name is required")
    @Size(min = 3, max = 50, message = "Policy name must be 3–50 characters")
    private String name;

    @Min(value = 1, message = "Rate limit must be at least 1")
    private int rateLimit;

    private boolean active;

    @NotEmpty(message = "Allowed endpoints cannot be empty")
    private List<@NotBlank(message = "Endpoint cannot be blank") String> allowedEndpoints;

    // ✅ NEW FIELD (CRITICAL)
    private Map<
            @NotBlank(message = "Endpoint key cannot be blank") String,
            @Min(value = 1, message = "Per-endpoint limit must be at least 1") Integer
            > endpointRateLimits;

    public PolicyRequest() {}

    public PolicyRequest(
            String name,
            int rateLimit,
            boolean active,
            List<String> allowedEndpoints,
            Map<String, Integer> endpointRateLimits
    ) {
        this.name = name;
        this.rateLimit = rateLimit;
        this.active = active;
        this.allowedEndpoints = allowedEndpoints;
        this.endpointRateLimits = endpointRateLimits;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getRateLimit() { return rateLimit; }
    public void setRateLimit(int rateLimit) { this.rateLimit = rateLimit; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public List<String> getAllowedEndpoints() { return allowedEndpoints; }
    public void setAllowedEndpoints(List<String> allowedEndpoints) {
        this.allowedEndpoints = allowedEndpoints;
    }

    // ✅ getters & setters for endpointRateLimits
    public Map<String, Integer> getEndpointRateLimits() {
        return endpointRateLimits;
    }

    public void setEndpointRateLimits(Map<String, Integer> endpointRateLimits) {
        this.endpointRateLimits = endpointRateLimits;
    }
}