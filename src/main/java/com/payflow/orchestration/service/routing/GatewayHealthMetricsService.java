package com.payflow.orchestration.service.routing;

import com.payflow.orchestration.gateway.GatewayType;
import com.payflow.orchestration.model.GatewayHealthMetric;
import com.payflow.orchestration.repository.GatewayHealthMetricRepository;
import com.payflow.orchestration.service.gateway.health.CircuitBreakerRegistry;
import com.payflow.orchestration.service.gateway.health.CircuitBreakerState;
import com.payflow.orchestration.service.gateway.health.GatewayHealthSnapshot;
import org.springframework.stereotype.Service;

@Service
public class GatewayHealthMetricsService {

    private final GatewayHealthMetricRepository gatewayHealthMetricRepository;

    private final CircuitBreakerRegistry circuitBreakerRegistry;

    public GatewayHealthMetricsService(
            GatewayHealthMetricRepository gatewayHealthMetricRepository,
            CircuitBreakerRegistry circuitBreakerRegistry
    ) {
        this.gatewayHealthMetricRepository = gatewayHealthMetricRepository;
        this.circuitBreakerRegistry = circuitBreakerRegistry;
    }

    /**
     * Returns latest health snapshot for routing.
     */
    public GatewayHealthSnapshot getSnapshot(
            GatewayType gatewayType
    ) {

        GatewayHealthMetric metric =
                gatewayHealthMetricRepository
                        .findFirstByGatewayOrderByRecordedAtDesc(
                                gatewayType.name()
                        );

        CircuitBreakerState circuitState =
                circuitBreakerRegistry
                        .getBreaker(gatewayType)
                        .getState();

        /*
         * No historical metrics available yet.
         * Return safe defaults.
         */
        if (metric == null) {

            return new GatewayHealthSnapshot(
                    gatewayType,
                    100.0,
                    100.0,
                    circuitState,
                    circuitState != CircuitBreakerState.OPEN
            );
        }

        return new GatewayHealthSnapshot(
                gatewayType,
                metric.getSuccessRate().doubleValue(),
                metric.getP95LatencyMs(),
                circuitState,
                circuitState != CircuitBreakerState.OPEN
        );
    }
}