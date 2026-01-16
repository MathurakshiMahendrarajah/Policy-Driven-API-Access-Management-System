package com.mathurakshi.apiaccessmanager.repository;

import com.mathurakshi.apiaccessmanager.entity.Policy;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PolicyRepository extends JpaRepository<Policy, Long> {
    Optional<Policy> findByName(String name);
}