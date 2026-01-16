package com.mathurakshi.apiaccessmanager.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "client_applications")
public class ClientApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name; // Client name

    @Column(nullable = false, unique = true)
    private String apiKey; // Unique API key

    @ManyToOne
    @JoinColumn(name = "policy_id")
    private Policy policy; // Assigned policy
    private boolean active = true;
    public ClientApplication() {}

    public ClientApplication(Long id, String name, String apiKey, Policy policy) {
        this.id = id;
        this.name = name;
        this.apiKey = apiKey;
        this.policy = policy;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getApiKey() { return apiKey; }
    public void setApiKey(String apiKey) { this.apiKey = apiKey; }

    public Policy getPolicy() { return policy; }
    public void setPolicy(Policy policy) { this.policy = policy; }

    public boolean isActive() { return active; }    // getter
    public void setActive(boolean active) { this.active = active; }
}