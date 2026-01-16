package com.mathurakshi.apiaccessmanager.service;

import com.mathurakshi.apiaccessmanager.dto.PolicyRequest;
import com.mathurakshi.apiaccessmanager.entity.Policy;
import com.mathurakshi.apiaccessmanager.exception.ResourceNotFoundException;
import com.mathurakshi.apiaccessmanager.repository.PolicyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PolicyService {

    private final PolicyRepository policyRepository;

    public PolicyService(PolicyRepository policyRepository) {
        this.policyRepository = policyRepository;
    }

    public Policy createPolicy(PolicyRequest request) {
        // Manual construction instead of builder
        Policy policy = new Policy();
        policy.setName(request.getName());
        policy.setRateLimit(request.getRateLimit());
        policy.setActive(request.isActive());
        policy.setAllowedEndpoints(request.getAllowedEndpoints());
        policy.setEndpointRateLimits(request.getEndpointRateLimits());
        return policyRepository.save(policy);
    }

    public List<Policy> getAllPolicies() {
        return policyRepository.findAll();
    }

    public Policy updatePolicyStatus(Long policyId, boolean active) {
        Policy policy = policyRepository.findById(policyId)
                .orElseThrow(() -> new ResourceNotFoundException("Policy not found"));
        policy.setActive(active);
        return policyRepository.save(policy);
    }
}