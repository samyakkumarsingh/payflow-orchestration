package com.payflow.orchestration.service.routing;

import com.payflow.orchestration.exception.NoAvailableGatewayException;
import com.payflow.orchestration.gateway.GatewayType;
import com.payflow.orchestration.model.GatewayScore;
import com.payflow.orchestration.service.gateway.health.CircuitBreakerState;
import com.payflow.orchestration.service.gateway.health.GatewayHealthSnapshot;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class GatewayRouter {

    private final GatewayHealthMetricsService healthMetricsService;

    private final RoutingScoreCalculator scoreCalculator;

    public GatewayRouter(
            GatewayHealthMetricsService healthMetricsService,
            RoutingScoreCalculator scoreCalculator
    ) {
        this.healthMetricsService = healthMetricsService;
        this.scoreCalculator = scoreCalculator;
    }

    /**
     * Selects best available gateway.
     */
    public GatewayType selectGateway() {

        List<GatewayScore> scores = new ArrayList<>();

        for (GatewayType gatewayType : GatewayType.values()) {

            GatewayHealthSnapshot snapshot =
                    healthMetricsService.getSnapshot(
                            gatewayType
                    );

            if (snapshot.getCircuitBreakerState()
                    == CircuitBreakerState.OPEN) {

                continue;
            }

            double costScore =
                    getCostScore(
                            gatewayType
                    );

            GatewayScore gatewayScore =
                    scoreCalculator.calculateScore(
                            snapshot,
                            costScore
                    );

            scores.add(
                    gatewayScore
            );
        }

        if (scores.isEmpty()) {

            throw new NoAvailableGatewayException(
                    "No gateway available for routing"
            );
        }

        Collections.sort(
                scores
        );

        return scores
                .get(0)
                .getGatewayType();
    }

    /**
     * Temporary static cost model.
     *
     * Future:
     * Read from routing_config table.
     */
    private double getCostScore(
            GatewayType gatewayType
    ) {

        return switch (gatewayType) {

            case UPI -> 95.0;

            case RAZORPAY -> 85.0;

            case PAYU -> 80.0;

            case STRIPE -> 75.0;
        };
    }
}