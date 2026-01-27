package com.mathurakshi.apiaccessmanager.controller;

import com.mathurakshi.apiaccessmanager.dto.ApiResponse;
import com.mathurakshi.apiaccessmanager.dto.ClientRequest;
import com.mathurakshi.apiaccessmanager.entity.ClientApplication;
import com.mathurakshi.apiaccessmanager.service.ApiUsageLogService;
import com.mathurakshi.apiaccessmanager.service.ClientApplicationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin/clients")
public class ClientApplicationController {

    private final ClientApplicationService clientService;
    private final ApiUsageLogService logService;

    public ClientApplicationController(ClientApplicationService clientService,
                                       ApiUsageLogService logService) {
        this.clientService = clientService;
        this.logService = logService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ClientApplication>> createClient(
            @Valid @RequestBody ClientRequest request) throws Exception {

        ClientApplication client = clientService.createClient(request);

        return ResponseEntity.status(201).body(
                new ApiResponse<>(
                        true,
                        "Client created successfully",
                        client
                )
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ClientApplication>>> getAllClients() {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Clients fetched successfully",
                        clientService.getAllClients()
                )
        );
    }

    @PatchMapping("/{clientId}/status")
    public ResponseEntity<ApiResponse<ClientApplication>> updateClientStatus(
            @PathVariable Long clientId,
            @RequestBody Map<String, Boolean> requestBody) {

        boolean active = requestBody.get("active");
        ClientApplication client = clientService.updateClientStatus(clientId, active);
        String message = active ? "Client enabled" : "Client disabled";
        return ResponseEntity.ok(new ApiResponse<>(true, message, client));
    }

    @PatchMapping("/{clientId}/apikey")
    public ResponseEntity<ApiResponse<String>> rotateApiKey(@PathVariable Long clientId) {
        String newKey = clientService.rotateApiKey(clientId);
        return ResponseEntity.ok(new ApiResponse<>(true, "API key rotated successfully", newKey));
    }

    @GetMapping("/{clientId}/analytics/count")
    public ResponseEntity<ApiResponse<Long>> getClientRequestCount(@PathVariable Long clientId) {
        long count = logService.getRequestCountByClient(clientId);
        return ResponseEntity.ok(new ApiResponse<>(true, "Request count fetched", count));
    }

    @GetMapping("/{clientId}/analytics/trends")
    public ResponseEntity<ApiResponse<Map<String, Long>>> getClientDailyTrends(@PathVariable Long clientId) {
        Map<String, Long> trends = logService.getDailyRequestCounts(clientId);
        return ResponseEntity.ok(new ApiResponse<>(true, "Daily trends fetched", trends));
    }

    @GetMapping("/{clientId}")
    public ResponseEntity<ApiResponse<ClientApplication>> getClientById(
            @PathVariable Long clientId) {
        ClientApplication client = clientService.getClientById(clientId);
        return ResponseEntity.ok(
                new ApiResponse<>(true, "Client fetched successfully", client)
        );
    }

    @PatchMapping("/{clientId}/policy/{policyId}")
    public ResponseEntity<ApiResponse<ClientApplication>> assignPolicy(
            @PathVariable Long clientId,
            @PathVariable Long policyId) {

        ClientApplication client = clientService.assignPolicy(clientId, policyId);
        return ResponseEntity.ok(
                new ApiResponse<>(true, "Policy assigned to client", client)
        );
    }
}