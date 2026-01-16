package com.mathurakshi.apiaccessmanager.dto;

public class AdminDashboardResponse {
    private long totalClients;
    private long totalPolicies;
    private long totalRequests;
    private long allowedRequests;
    private long blockedRequests;

    // Getters and setters
    public long getTotalClients() { return totalClients; }
    public void setTotalClients(long totalClients) { this.totalClients = totalClients; }

    public long getTotalPolicies() { return totalPolicies; }
    public void setTotalPolicies(long totalPolicies) { this.totalPolicies = totalPolicies; }

    public long getTotalRequests() { return totalRequests; }
    public void setTotalRequests(long totalRequests) { this.totalRequests = totalRequests; }

    public long getAllowedRequests() { return allowedRequests; }
    public void setAllowedRequests(long allowedRequests) { this.allowedRequests = allowedRequests; }

    public long getBlockedRequests() { return blockedRequests; }
    public void setBlockedRequests(long blockedRequests) { this.blockedRequests = blockedRequests; }
}