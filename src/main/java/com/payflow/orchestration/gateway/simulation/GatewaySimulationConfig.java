package com.payflow.orchestration.gateway.simulation;

public class GatewaySimulationConfig {

    /**
     * Defines what type of simulated response should occur.
     */
    private GatewaySimulationType simulationType;

    /**
     * Artificial delay added before gateway responds.
     */
    private long delayMillis;

    public GatewaySimulationConfig() {
    }

    public GatewaySimulationConfig(
            GatewaySimulationType simulationType,
            long delayMillis
    ) {
        this.simulationType = simulationType;
        this.delayMillis = delayMillis;
    }

    public GatewaySimulationType getSimulationType() {
        return simulationType;
    }

    public void setSimulationType(GatewaySimulationType simulationType) {
        this.simulationType = simulationType;
    }

    public long getDelayMillis() {
        return delayMillis;
    }

    public void setDelayMillis(long delayMillis) {
        this.delayMillis = delayMillis;
    }
}