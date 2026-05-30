package com.payflow.orchestration.repository;

import com.payflow.orchestration.model.GatewayHealthMetric;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface GatewayHealthMetricRepository
        extends JpaRepository<GatewayHealthMetric, UUID> {

    /**
     * Returns all metrics for a gateway ordered
     * by most recent first.
     */
    List<GatewayHealthMetric> findByGatewayOrderByRecordedAtDesc(
            String gateway
    );

    /**
     * Returns latest metric for a gateway.
     */
    GatewayHealthMetric findFirstByGatewayOrderByRecordedAtDesc(
            String gateway
    );
}