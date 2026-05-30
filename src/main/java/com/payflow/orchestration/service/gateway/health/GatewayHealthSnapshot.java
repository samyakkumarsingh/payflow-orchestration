package com.payflow.orchestration.service.gateway.health;

import com.payflow.orchestration.gateway.GatewayType;

/**
 * Immutable snapshot representing current gateway health.
 *
 * Used by routing logic to evaluate gateway suitability
 * without exposing internal health-tracking implementation.
 */
public class GatewayHealthSnapshot {

    private final GatewayType gatewayType;

    /**
     * Success rate percentage.
     * Example:
     * 98.5 = 98.5%
     */
    private final double successRate;

    /**
     * Average latency in milliseconds.
     */
    private final double averageLatencyMs;

    /**
     * Current circuit breaker state.
     */
    private final CircuitBreakerState circuitBreakerState;

    /**
     * Indicates whether requests are currently allowed.
     */
    private final boolean availableForRouting;

    public GatewayHealthSnapshot(
            GatewayType gatewayType,
            double successRate,
            double averageLatencyMs,
            CircuitBreakerState circuitBreakerState,
            boolean availableForRouting
    ) {
        this.gatewayType = gatewayType;
        this.successRate = successRate;
        this.averageLatencyMs = averageLatencyMs;
        this.circuitBreakerState = circuitBreakerState;
        this.availableForRouting = availableForRouting;
    }

    public GatewayType getGatewayType() {
        return gatewayType;
    }

    public double getSuccessRate() {
        return successRate;
    }

    public double getAverageLatencyMs() {
        return averageLatencyMs;
    }

    public CircuitBreakerState getCircuitBreakerState() {
        return circuitBreakerState;
    }

    public boolean isAvailableForRouting() {
        return availableForRouting;
    }

    @Override
    public String toString() {
        return "GatewayHealthSnapshot{" +
                "gatewayType=" + gatewayType +
                ", successRate=" + successRate +
                ", averageLatencyMs=" + averageLatencyMs +
                ", circuitBreakerState=" + circuitBreakerState +
                ", availableForRouting=" + availableForRouting +
                '}';
    }
}