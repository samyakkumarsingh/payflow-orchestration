package com.payflow.orchestration.model;

import com.payflow.orchestration.gateway.GatewayType;

/**
 * Represents a calculated routing score for a gateway.
 *
 * Produced by RoutingScoreCalculator and consumed by GatewayRouter.
 */
public class GatewayScore implements Comparable<GatewayScore> {

    private final GatewayType gatewayType;

    /**
     * Final weighted score.
     */
    private final double score;

    /**
     * Success rate contribution.
     */
    private final double successRateScore;

    /**
     * Latency contribution.
     */
    private final double latencyScore;

    /**
     * Cost contribution.
     */
    private final double costScore;

    public GatewayScore(
            GatewayType gatewayType,
            double score,
            double successRateScore,
            double latencyScore,
            double costScore
    ) {
        this.gatewayType = gatewayType;
        this.score = score;
        this.successRateScore = successRateScore;
        this.latencyScore = latencyScore;
        this.costScore = costScore;
    }

    public GatewayType getGatewayType() {
        return gatewayType;
    }

    public double getScore() {
        return score;
    }

    public double getSuccessRateScore() {
        return successRateScore;
    }

    public double getLatencyScore() {
        return latencyScore;
    }

    public double getCostScore() {
        return costScore;
    }

    /**
     * Descending sort.
     * Highest score first.
     */
    @Override
    public int compareTo(GatewayScore other) {
        return Double.compare(
                other.score,
                this.score
        );
    }

    @Override
    public String toString() {
        return "GatewayScore{" +
                "gatewayType=" + gatewayType +
                ", score=" + score +
                ", successRateScore=" + successRateScore +
                ", latencyScore=" + latencyScore +
                ", costScore=" + costScore +
                '}';
    }
}