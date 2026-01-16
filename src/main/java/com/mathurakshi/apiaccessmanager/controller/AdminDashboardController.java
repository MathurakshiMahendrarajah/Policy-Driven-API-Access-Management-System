package com.mathurakshi.apiaccessmanager.controller;

import com.mathurakshi.apiaccessmanager.dto.AdminDashboardResponse;
import com.mathurakshi.apiaccessmanager.service.AdminDashboardService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.mathurakshi.apiaccessmanager.dto.ApiResponse;

@RestController
@RequestMapping("/admin/dashboard")
public class AdminDashboardController {

    private final AdminDashboardService dashboardService;

    public AdminDashboardController(AdminDashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<AdminDashboardResponse>> getDashboard() {
        AdminDashboardResponse response = dashboardService.getDashboardMetrics();
        return ResponseEntity.ok(
                new ApiResponse<>(true, "Dashboard metrics fetched successfully", response)
        );
    }
}