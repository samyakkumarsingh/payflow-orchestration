package com.payflow.orchestration.gateway.common;

import com.payflow.orchestration.gateway.GatewayResponse;
import com.payflow.orchestration.gateway.GatewayResponseStatus;
import com.payflow.orchestration.gateway.PaymentGateway;
import com.payflow.orchestration.gateway.simulation.GatewaySimulationConfig;
import com.payflow.orchestration.gateway.simulation.GatewaySimulationType;

import java.time.Instant;
import java.util.UUID;

public abstract class AbstractMockGatewayAdapter implements PaymentGateway {

    /**
     * Simulates gateway payment processing.
     */
    @Override
    public GatewayResponse processPayment(
            Long amount,
            String currency,
            GatewaySimulationConfig simulationConfig
    ) {

        GatewaySimulationType simulationType =
                simulationConfig.getSimulationType();

        Long latencyMs =
                simulationConfig.getLatencyMs();

        switch (simulationType) {

            case SUCCESS -> {
                return buildResponse(
                        GatewayResponseStatus.SUCCESS,
                        generateGatewayReference(),
                        "Payment authorised successfully",
                        false,
                        latencyMs
                );
            }

            case DECLINE -> {
                return buildResponse(
                        GatewayResponseStatus.DECLINED,
                        generateGatewayReference(),
                        "Payment declined by gateway",
                        false,
                        latencyMs
                );
            }

            case TIMEOUT -> {
                return buildResponse(
                        GatewayResponseStatus.TIMEOUT,
                        generateGatewayReference(),
                        "Gateway timeout occurred",
                        true,
                        latencyMs
                );
            }

            case ERROR -> {
                return buildResponse(
                        GatewayResponseStatus.ERROR,
                        generateGatewayReference(),
                        "Gateway internal error",
                        true,
                        latencyMs
                );
            }

            case RATE_LIMIT -> {
                return buildResponse(
                        GatewayResponseStatus.RATE_LIMITED,
                        generateGatewayReference(),
                        "Gateway rate limit exceeded",
                        true,
                        latencyMs
                );
            }

            default -> throw new IllegalArgumentException(
                    "Unsupported simulation type: " + simulationType
            );
        }
    }

    /**
     * Builds a normalized gateway response.
     */
    protected GatewayResponse buildResponse(
            GatewayResponseStatus status,
            String gatewayReference,
            String message,
            boolean retryable,
            Long latencyMs
    ) {

        return new GatewayResponse(
                getGatewayType(),
                status,
                gatewayReference,
                message,
                retryable,
                latencyMs,
                Instant.now()
        );
    }

    /**
     * Generates mock gateway transaction reference.
     */
    protected String generateGatewayReference() {

        String prefix = switch (getGatewayType()) {

            case RAZORPAY -> "pay_";

            case STRIPE -> "pi_";

            case PAYU -> "payu_";

            case UPI -> "upi_";
        };

        return prefix + UUID.randomUUID()
                .toString()
                .replace("-", "")
                .substring(0, 12);
    }
}