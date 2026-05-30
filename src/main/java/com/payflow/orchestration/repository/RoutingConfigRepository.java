package com.payflow.orchestration.repository;

import com.payflow.orchestration.model.RoutingConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface RoutingConfigRepository
        extends JpaRepository<RoutingConfig, UUID> {

}