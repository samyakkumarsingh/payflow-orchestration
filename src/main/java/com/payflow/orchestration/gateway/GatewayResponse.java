package com.payflow.orchestration.gateway;

import java.time.Instant;

public class GatewayResponse {

    private GatewayType gatewayType;

    private GatewayResponseStatus status;

    /**
     * Gateway-specific transaction/reference ID.
     * Example:
     * pay_abc123 (Razorpay)
     * pi_xyz789 (Stripe)
     */
    private String gatewayReference;

    /**
     * Human-readable message describing the outcome.
     */
    private String message;

    /**
     * Indicates whether this failure can be retried safely.
     */
    private boolean retryable;

    /**
     * Total gateway processing latency in milliseconds.
     */
    private Long latencyMs;

    /**
     * Timestamp when gateway processing completed.
     */
    private Instant processedAt;

    public GatewayResponse() {
    }

    public GatewayResponse(
            GatewayType gatewayType,
            GatewayResponseStatus status,
            String gatewayReference,
            String message,
            boolean retryable,
            Long latencyMs,
            Instant processedAt
    ) {
        this.gatewayType = gatewayType;
        this.status = status;
        this.gatewayReference = gatewayReference;
        this.message = message;
        this.retryable = retryable;
        this.latencyMs = latencyMs;
        this.processedAt = processedAt;
    }

    public GatewayType getGatewayType() {
        return gatewayType;
    }

    public void setGatewayType(GatewayType gatewayType) {
        this.gatewayType = gatewayType;
    }

    public GatewayResponseStatus getStatus() {
        return status;
    }

    public void setStatus(GatewayResponseStatus status) {
        this.status = status;
    }

    public String getGatewayReference() {
        return gatewayReference;
    }

    public void setGatewayReference(String gatewayReference) {
        this.gatewayReference = gatewayReference;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isRetryable() {
        return retryable;
    }

    public void setRetryable(boolean retryable) {
        this.retryable = retryable;
    }

    public Long getLatencyMs() {
        return latencyMs;
    }

    public void setLatencyMs(Long latencyMs) {
        this.latencyMs = latencyMs;
    }

    public Instant getProcessedAt() {
        return processedAt;
    }

    public void setProcessedAt(Instant processedAt) {
        this.processedAt = processedAt;
    }
}