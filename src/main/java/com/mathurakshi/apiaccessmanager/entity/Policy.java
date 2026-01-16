package com.mathurakshi.apiaccessmanager.entity;

import jakarta.persistence.*;
import java.util.List;
import java.util.Map;

@Entity
@Table(name = "policies")
public class Policy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;  // Policy name

    @Column(nullable = false)
    private Integer rateLimit; // Max requests per minute (default/global)

    @Column(nullable = false)
    private Boolean active; // true or false

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "policy_endpoints", joinColumns = @JoinColumn(name = "policy_id"))
    @Column(name = "endpoint")
    private List<String> allowedEndpoints; // List of allowed endpoints

    // New field: per-endpoint rate limits
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "policy_endpoint_limits", joinColumns = @JoinColumn(name = "policy_id"))
    @MapKeyColumn(name = "endpoint")
    @Column(name = "per_rate_limit")
    private Map<String, Integer> endpointRateLimits;

    // Default constructor
    public Policy() {}

    // All-args constructor
    public Policy(Long id, String name, Integer rateLimit, Boolean active, List<String> allowedEndpoints, Map<String, Integer> endpointRateLimits) {
        this.id = id;
        this.name = name;
        this.rateLimit = rateLimit;
        this.active = active;
        this.allowedEndpoints = allowedEndpoints;
        this.endpointRateLimits = endpointRateLimits;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getRateLimit() { return rateLimit; }
    public void setRateLimit(Integer rateLimit) { this.rateLimit = rateLimit; }

    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }

    public List<String> getAllowedEndpoints() { return allowedEndpoints; }
    public void setAllowedEndpoints(List<String> allowedEndpoints) { this.allowedEndpoints = allowedEndpoints; }

    public Map<String, Integer> getEndpointRateLimits() { return endpointRateLimits; }
    public void setEndpointRateLimits(Map<String, Integer> endpointRateLimits) { this.endpointRateLimits = endpointRateLimits; }
}