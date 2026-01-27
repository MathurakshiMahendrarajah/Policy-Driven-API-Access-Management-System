package com.mathurakshi.apiaccessmanager.repository;

import com.mathurakshi.apiaccessmanager.entity.ApiUsageLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApiUsageLogRepository extends JpaRepository<ApiUsageLog, Long> {
    List<ApiUsageLog> findByClientId(Long clientId);
    long countByStatus(String status);

    long countByClientId(Long clientId);
    long countByClientIdAndStatus(Long clientId, String status);
}