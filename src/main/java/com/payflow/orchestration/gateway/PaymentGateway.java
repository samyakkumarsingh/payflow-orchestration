package com.payflow.orchestration.gateway;

import com.payflow.orchestration.gateway.simulation.GatewaySimulationConfig;

public interface PaymentGateway {

    /**
     * Returns the type of gateway.
     */
    GatewayType getGatewayType();

    /**
     * Simulates an authorization/payment request.
     */
    GatewayResponse processPayment(
            Long amount,
            String currency,
            GatewaySimulationConfig simulationConfig
    );
}