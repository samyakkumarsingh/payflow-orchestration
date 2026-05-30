package com.payflow.orchestration.gateway.simulation;

public class GatewaySimulationConfig {

    /**
     * Determines the simulated gateway behavior.
     */
    private GatewaySimulationType simulationType;

    /**
     * Simulated gateway processing latency in milliseconds.
     */
    private Long latencyMs;

    public GatewaySimulationConfig() {
    }

    public GatewaySimulationConfig(
            GatewaySimulationType simulationType,
            Long latencyMs
    ) {
        this.simulationType = simulationType;
        this.latencyMs = latencyMs;
    }

    public GatewaySimulationType getSimulationType() {
        return simulationType;
    }

    public void setSimulationType(
            GatewaySimulationType simulationType
    ) {
        this.simulationType = simulationType;
    }

    public Long getLatencyMs() {
        return latencyMs;
    }

    public void setLatencyMs(Long latencyMs) {
        this.latencyMs = latencyMs;
    }
}