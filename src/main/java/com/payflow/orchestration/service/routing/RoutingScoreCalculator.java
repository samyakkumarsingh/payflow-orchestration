package com.payflow.orchestration.service.routing;

import com.payflow.orchestration.config.RoutingConstants;
import com.payflow.orchestration.model.GatewayScore;
import com.payflow.orchestration.service.gateway.health.GatewayHealthSnapshot;
import org.springframework.stereotype.Service;

/**
 * Calculates routing score for a gateway.
 *
 * Current implementation uses default routing weights.
 *
 * Future:
 * Replace constants with values loaded from routing_config table.
 */
@Service
public class RoutingScoreCalculator {

    public GatewayScore calculateScore(
            GatewayHealthSnapshot snapshot,
            double costScore
    ) {

        double successRateScore =
                normalizeSuccessRate(
                        snapshot.getSuccessRate()
                );

        double latencyScore =
                normalizeLatency(
                        snapshot.getAverageLatencyMs()
                );

        double normalizedCostScore =
                normalizeCost(
                        costScore
                );

        double finalScore =
                (successRateScore * RoutingConstants.SUCCESS_RATE_WEIGHT)
                        + (latencyScore * RoutingConstants.LATENCY_WEIGHT)
                        + (normalizedCostScore * RoutingConstants.COST_WEIGHT);

        return new GatewayScore(
                snapshot.getGatewayType(),
                finalScore,
                successRateScore,
                latencyScore,
                normalizedCostScore
        );
    }

    /**
     * Converts success rate percentage to 0-1 scale.
     */
    private double normalizeSuccessRate(
            double successRate
    ) {
        return successRate / 100.0;
    }

    /**
     * Lower latency should produce higher score.
     */
    private double normalizeLatency(
            double latencyMs
    ) {

        double normalized =
                1.0 - (
                        latencyMs
                                / RoutingConstants.MAX_HEALTHY_LATENCY_MS
                );

        return Math.max(
                0.0,
                normalized
        );
    }

    /**
     * Converts cost score from 0-100 to 0-1 scale.
     */
    private double normalizeCost(
            double costScore
    ) {
        return costScore / 100.0;
    }
}