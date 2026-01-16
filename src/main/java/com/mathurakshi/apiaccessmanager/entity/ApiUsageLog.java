package com.mathurakshi.apiaccessmanager.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "api_usage_logs")
public class ApiUsageLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private ClientApplication client; // Who called

    @Column(nullable = false)
    private String endpoint; // API path

    @Column(nullable = false)
    private LocalDateTime timestamp; // When

    @Column(nullable = false)
    private String status; // ALLOWED / BLOCKED

    // ===== Constructors =====
    public ApiUsageLog() {
    }

    public ApiUsageLog(Long id, ClientApplication client, String endpoint, LocalDateTime timestamp, String status) {
        this.id = id;
        this.client = client;
        this.endpoint = endpoint;
        this.timestamp = timestamp;
        this.status = status;
    }

    // ===== Getters and Setters =====
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ClientApplication getClient() {
        return client;
    }

    public void setClient(ClientApplication client) {
        this.client = client;
    }

    public String getEndpoint() {
        return endpoint;
    }

    public void setEndpoint(String endpoint) {
        this.endpoint = endpoint;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}