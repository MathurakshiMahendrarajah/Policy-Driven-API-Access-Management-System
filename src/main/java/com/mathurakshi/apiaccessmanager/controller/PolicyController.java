package com.mathurakshi.apiaccessmanager.controller;

import com.mathurakshi.apiaccessmanager.dto.ApiResponse;
import com.mathurakshi.apiaccessmanager.dto.PolicyRequest;
import com.mathurakshi.apiaccessmanager.entity.Policy;
import com.mathurakshi.apiaccessmanager.service.PolicyService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin/policies")
public class PolicyController {

    private final PolicyService policyService;

    public PolicyController(PolicyService policyService) {
        this.policyService = policyService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Policy>> createPolicy(
            @Valid @RequestBody PolicyRequest request) {

        Policy policy = policyService.createPolicy(request);

        return ResponseEntity.status(201).body(
                new ApiResponse<>(
                        true,
                        "Policy created successfully",
                        policy
                )
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Policy>>> getAllPolicies() {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Policies fetched successfully",
                        policyService.getAllPolicies()
                )
        );
    }

    @PatchMapping("/{policyId}/status")
    public ResponseEntity<ApiResponse<Policy>> updatePolicyStatus(
            @PathVariable Long policyId,
            @RequestBody Map<String, Boolean> requestBody) {

        boolean active = requestBody.get("active");
        Policy policy = policyService.updatePolicyStatus(policyId, active);
        String message = active ? "Policy enabled" : "Policy disabled";
        return ResponseEntity.ok(new ApiResponse<>(true, message, policy));
    }

    @GetMapping("/{policyId}")
    public ResponseEntity<ApiResponse<Policy>> getPolicyById(@PathVariable Long policyId) {
        Policy policy = policyService.getPolicyById(policyId);
        return ResponseEntity.ok(
                new ApiResponse<>(true, "Policy fetched successfully", policy)
        );
    }

    @PatchMapping("/{policyId}")
    public ResponseEntity<ApiResponse<Policy>> updatePolicy(
            @PathVariable Long policyId,
            @Valid @RequestBody PolicyRequest request) {

        Policy updatedPolicy = policyService.updatePolicy(policyId, request);
        return ResponseEntity.ok(
                new ApiResponse<>(true, "Policy updated successfully", updatedPolicy)
        );
    }
}