package com.mathurakshi.apiaccessmanager.controller;

import com.mathurakshi.apiaccessmanager.dto.ApiResponse;
import com.mathurakshi.apiaccessmanager.entity.ApiUsageLog;
import com.mathurakshi.apiaccessmanager.service.ApiUsageLogService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/usage")
public class ApiUsageLogController {

    private final ApiUsageLogService logService;

    public ApiUsageLogController(ApiUsageLogService logService) {
        this.logService = logService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ApiUsageLog>>> getAllLogs() {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Usage logs fetched successfully",
                        logService.getAllLogs()
                )
        );
    }

    @GetMapping("/client/{clientId}")
    public ResponseEntity<ApiResponse<List<ApiUsageLog>>> getLogsByClient(
            @PathVariable Long clientId) {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Client usage logs fetched successfully",
                        logService.getLogsByClientId(clientId)
                )
        );
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<ApiUsageLog>>> searchLogs(
            @RequestParam(required = false) Long clientId,
            @RequestParam(required = false) String endpoint,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String fromDate,  // format: YYYY-MM-DD
            @RequestParam(required = false) String toDate
    ) {

        List<ApiUsageLog> logs = logService.searchLogs(clientId, endpoint, status, fromDate, toDate);
        return ResponseEntity.ok(new ApiResponse<>(true, "Logs fetched successfully", logs));
    }

    @GetMapping("/paged")
    public ResponseEntity<ApiResponse<Page<ApiUsageLog>>> getLogsPaged(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Page<ApiUsageLog> logs = logService.getLogsPaged(PageRequest.of(page, size));
        return ResponseEntity.ok(new ApiResponse<>(true, "Paged logs fetched successfully", logs));
    }
}