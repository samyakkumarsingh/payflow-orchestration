package com.payflow.orchestration.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "gateway_routes")
public class RoutingDecision {

    @Id
    private UUID id;

    @Column(name = "transaction_id", nullable = false)
    private UUID transactionId;

    @Column(nullable = false, length = 50)
    private String gateway;

    @Column(name = "routing_score", nullable = false)
    private BigDecimal routingScore;

    @Column(name = "success_rate_score")
    private BigDecimal successRateScore;

    @Column(name = "latency_score")
    private BigDecimal latencyScore;

    @Column(name = "cost_score")
    private BigDecimal costScore;

    @Column(name = "health_score")
    private BigDecimal healthScore;

    @Column(name = "fit_score")
    private BigDecimal fitScore;

    @Column(nullable = false)
    private Boolean selected;

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;

    public RoutingDecision() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(UUID transactionId) {
        this.transactionId = transactionId;
    }

    public String getGateway() {
        return gateway;
    }

    public void setGateway(String gateway) {
        this.gateway = gateway;
    }

    public BigDecimal getRoutingScore() {
        return routingScore;
    }

    public void setRoutingScore(BigDecimal routingScore) {
        this.routingScore = routingScore;
    }

    public BigDecimal getSuccessRateScore() {
        return successRateScore;
    }

    public void setSuccessRateScore(BigDecimal successRateScore) {
        this.successRateScore = successRateScore;
    }

    public BigDecimal getLatencyScore() {
        return latencyScore;
    }

    public void setLatencyScore(BigDecimal latencyScore) {
        this.latencyScore = latencyScore;
    }

    public BigDecimal getCostScore() {
        return costScore;
    }

    public void setCostScore(BigDecimal costScore) {
        this.costScore = costScore;
    }

    public BigDecimal getHealthScore() {
        return healthScore;
    }

    public void setHealthScore(BigDecimal healthScore) {
        this.healthScore = healthScore;
    }

    public BigDecimal getFitScore() {
        return fitScore;
    }

    public void setFitScore(BigDecimal fitScore) {
        this.fitScore = fitScore;
    }

    public Boolean getSelected() {
        return selected;
    }

    public void setSelected(Boolean selected) {
        this.selected = selected;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }
}