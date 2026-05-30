package com.payflow.orchestration.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

/**
 * Historical gateway health metrics used
 * by routing and circuit breaker logic.
 */
@Entity
@Table(name = "gateway_health_metrics")
public class GatewayHealthMetric {

    @Id
    private UUID id;

    @Column(nullable = false, length = 50)
    private String gateway;

    @Column(name = "payment_method", nullable = false, length = 50)
    private String paymentMethod;

    @Column(name = "success_rate", nullable = false)
    private BigDecimal successRate;

    @Column(name = "p95_latency_ms", nullable = false)
    private Integer p95LatencyMs;

    @Column(name = "total_requests", nullable = false)
    private Integer totalRequests;

    @Column(name = "failed_requests", nullable = false)
    private Integer failedRequests;

    @Column(name = "circuit_state", nullable = false, length = 20)
    private String circuitState;

    @Column(name = "recorded_at", nullable = false)
    private OffsetDateTime recordedAt;

    public GatewayHealthMetric() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getGateway() {
        return gateway;
    }

    public void setGateway(String gateway) {
        this.gateway = gateway;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public BigDecimal getSuccessRate() {
        return successRate;
    }

    public void setSuccessRate(BigDecimal successRate) {
        this.successRate = successRate;
    }

    public Integer getP95LatencyMs() {
        return p95LatencyMs;
    }

    public void setP95LatencyMs(Integer p95LatencyMs) {
        this.p95LatencyMs = p95LatencyMs;
    }

    public Integer getTotalRequests() {
        return totalRequests;
    }

    public void setTotalRequests(Integer totalRequests) {
        this.totalRequests = totalRequests;
    }

    public Integer getFailedRequests() {
        return failedRequests;
    }

    public void setFailedRequests(Integer failedRequests) {
        this.failedRequests = failedRequests;
    }

    public String getCircuitState() {
        return circuitState;
    }

    public void setCircuitState(String circuitState) {
        this.circuitState = circuitState;
    }

    public OffsetDateTime getRecordedAt() {
        return recordedAt;
    }

    public void setRecordedAt(OffsetDateTime recordedAt) {
        this.recordedAt = recordedAt;
    }
}