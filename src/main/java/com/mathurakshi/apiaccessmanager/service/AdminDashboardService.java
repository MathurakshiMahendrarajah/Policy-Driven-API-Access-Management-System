package com.mathurakshi.apiaccessmanager.service;

import com.mathurakshi.apiaccessmanager.dto.AdminDashboardResponse;
import com.mathurakshi.apiaccessmanager.repository.ApiUsageLogRepository;
import com.mathurakshi.apiaccessmanager.repository.ClientApplicationRepository;
import com.mathurakshi.apiaccessmanager.repository.PolicyRepository;
import org.springframework.stereotype.Service;

@Service
public class AdminDashboardService {

    private final ClientApplicationRepository clientRepo;
    private final PolicyRepository policyRepo;
    private final ApiUsageLogRepository logRepo;

    public AdminDashboardService(ClientApplicationRepository clientRepo,
                                 PolicyRepository policyRepo,
                                 ApiUsageLogRepository logRepo) {
        this.clientRepo = clientRepo;
        this.policyRepo = policyRepo;
        this.logRepo = logRepo;
    }

    public AdminDashboardResponse getDashboardMetrics() {
        AdminDashboardResponse response = new AdminDashboardResponse();
        response.setTotalClients(clientRepo.count());
        response.setTotalPolicies(policyRepo.count());
        response.setTotalRequests(logRepo.count());
        response.setAllowedRequests(logRepo.countByStatus("ALLOWED"));
        response.setBlockedRequests(logRepo.countByStatus("BLOCKED"));
        return response;
    }
}