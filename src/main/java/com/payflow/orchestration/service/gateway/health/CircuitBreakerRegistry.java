package com.payflow.orchestration.service.gateway.health;

import com.payflow.orchestration.config.RoutingConstants;
import com.payflow.orchestration.gateway.GatewayType;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.EnumMap;
import java.util.Map;

/**
 * Central registry managing circuit breakers per gateway.
 *
 * Ensures:
 * - Single breaker instance per gateway
 * - Centralized breaker lifecycle management
 * - Consistent gateway health state across orchestration
 */
@Component
public class CircuitBreakerRegistry {

    /**
     * Stores gateway-specific circuit breakers.
     */
    private final Map<GatewayType, CircuitBreaker> breakers =
            new EnumMap<>(GatewayType.class);

    public CircuitBreakerRegistry() {

        initializeBreakers();
    }

    /**
     * Returns circuit breaker for gateway.
     */
    public CircuitBreaker getBreaker(
            GatewayType gatewayType
    ) {

        return breakers.get(gatewayType);
    }

    /**
     * Initializes default breaker instances.
     */
    private void initializeBreakers() {

        for (GatewayType gatewayType : GatewayType.values()) {

            CircuitBreaker breaker = new CircuitBreaker(
                    RoutingConstants.DEFAULT_FAILURE_THRESHOLD,
                    Duration.ofSeconds(
                            RoutingConstants.DEFAULT_OPEN_TIMEOUT_SECONDS
                    ),
                    RoutingConstants.DEFAULT_HALF_OPEN_SUCCESS_THRESHOLD
            );

            breakers.put(gatewayType, breaker);
        }
    }
}