package com.mathurakshi.apiaccessmanager.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ClientRequest {

    @NotBlank(message = "Client name is required")
    @Size(min = 3, max = 50, message = "Client name must be between 3 and 50 characters")
    private String name;

    @NotNull(message = "Policy ID is required")
    private Long policyId;

    public ClientRequest() {}

    public ClientRequest(String name, Long policyId) {
        this.name = name;
        this.policyId = policyId;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Long getPolicyId() { return policyId; }
    public void setPolicyId(Long policyId) { this.policyId = policyId; }
}