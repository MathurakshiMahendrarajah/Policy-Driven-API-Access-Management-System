package com.mathurakshi.apiaccessmanager.repository;

import com.mathurakshi.apiaccessmanager.entity.ClientApplication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClientApplicationRepository extends JpaRepository<ClientApplication, Long> {
    Optional<ClientApplication> findByApiKey(String apiKey);
}