package com.mathurakshi.apiaccessmanager.controller;

import com.mathurakshi.apiaccessmanager.dto.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/client")
public class ClientDataController {

    @GetMapping("/data")
    public ResponseEntity<ApiResponse<String>> getData() {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Client data fetched successfully",
                        "This is client data response!"
                )
        );
    }
}