package com.payflow.orchestration.repository;

import com.payflow.orchestration.model.RoutingDecision;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface RoutingDecisionRepository
        extends JpaRepository<RoutingDecision, UUID> {

    List<RoutingDecision> findByTransactionId(
            UUID transactionId
    );

    RoutingDecision findFirstByTransactionIdOrderByCreatedAtDesc(
            UUID transactionId
    );
}