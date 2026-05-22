package com.payflow.orchestration.gateway.common;

import com.payflow.orchestration.gateway.GatewayResponse;
import com.payflow.orchestration.gateway.GatewayResponseStatus;
import com.payflow.orchestration.gateway.GatewayType;
import com.payflow.orchestration.gateway.PaymentGateway;
import com.payflow.orchestration.gateway.simulation.GatewaySimulationConfig;
import com.payflow.orchestration.gateway.simulation.GatewaySimulationType;

import java.util.UUID;

public abstract class AbstractMockGatewayAdapter implements PaymentGateway {

    /**
     * Executes simulated payment flow.
     */
    @Override
    public GatewayResponse processPayment(
            Long amount,
            String currency,
            GatewaySimulationConfig simulationConfig
    ) {

        simulateDelay(simulationConfig.getDelayMillis());

        GatewaySimulationType simulationType = simulationConfig.getSimulationType();

        return switch (simulationType) {

            case SUCCESS -> buildResponse(
                    GatewayResponseStatus.SUCCESS,
                    generateGatewayReference(),
                    "Payment authorized successfully",
                    false
            );

            case DECLINE -> buildResponse(
                    GatewayResponseStatus.DECLINED,
                    generateGatewayReference(),
                    "Payment declined by gateway",
                    false
            );

            case TIMEOUT -> buildResponse(
                    GatewayResponseStatus.TIMEOUT,
                    null,
                    "Gateway timeout occurred",
                    true
            );

            case ERROR -> buildResponse(
                    GatewayResponseStatus.ERROR,
                    null,
                    "Internal gateway error",
                    true
            );

            case RATE_LIMIT -> buildResponse(
                    GatewayResponseStatus.RATE_LIMITED,
                    null,
                    "Gateway rate limit exceeded",
                    true
            );
        };
    }

    /**
     * Adds artificial latency to simulate real gateway response time.
     */
    protected void simulateDelay(long delayMillis) {

        if (delayMillis <= 0) {
            return;
        }

        try {
            Thread.sleep(delayMillis);

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            throw new RuntimeException(
                    "Gateway simulation interrupted",
                    e
            );
        }
    }

    /**
     * Builds normalized orchestration response.
     */
    protected GatewayResponse buildResponse(
            GatewayResponseStatus status,
            String gatewayReference,
            String message,
            boolean retryable
    ) {

        return new GatewayResponse(
                getGatewayType(),
                status,
                gatewayReference,
                message,
                retryable
        );
    }

    /**
     * Generates mock gateway transaction reference.
     */
    protected String generateGatewayReference() {

        return getGatewayType().name() + "_" +
                UUID.randomUUID().toString().replace("-", "");
    }

    /**
     * Each concrete adapter must identify itself.
     */
    @Override
    public abstract GatewayType getGatewayType();
}