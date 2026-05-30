package com.payflow.orchestration.service.routing;

import com.payflow.orchestration.gateway.GatewayType;
import com.payflow.orchestration.model.GatewayScore;
import com.payflow.orchestration.service.gateway.health.CircuitBreakerState;
import com.payflow.orchestration.service.gateway.health.GatewayHealthSnapshot;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RoutingScoreCalculatorTest {

    private final RoutingScoreCalculator calculator =
            new RoutingScoreCalculator();

    @Test
    void shouldCalculateScoreForHealthyGateway() {

        GatewayHealthSnapshot snapshot =
                new GatewayHealthSnapshot(
                        GatewayType.RAZORPAY,
                        98.0,
                        100.0,
                        CircuitBreakerState.CLOSED,
                        true
                );

        GatewayScore score =
                calculator.calculateScore(
                        snapshot,
                        85.0
                );

        assertNotNull(score);

        assertEquals(
                GatewayType.RAZORPAY,
                score.getGatewayType()
        );

        assertTrue(
                score.getScore() > 0
        );
    }

    @Test
    void shouldNormalizeSuccessRateCorrectly() {

        GatewayHealthSnapshot snapshot =
                new GatewayHealthSnapshot(
                        GatewayType.STRIPE,
                        100.0,
                        100.0,
                        CircuitBreakerState.CLOSED,
                        true
                );

        GatewayScore score =
                calculator.calculateScore(
                        snapshot,
                        80.0
                );

        assertEquals(
                1.0,
                score.getSuccessRateScore(),
                0.0001
        );
    }

    @Test
    void shouldNormalizeCostCorrectly() {

        GatewayHealthSnapshot snapshot =
                new GatewayHealthSnapshot(
                        GatewayType.PAYU,
                        90.0,
                        100.0,
                        CircuitBreakerState.CLOSED,
                        true
                );

        GatewayScore score =
                calculator.calculateScore(
                        snapshot,
                        75.0
                );

        assertEquals(
                0.75,
                score.getCostScore(),
                0.0001
        );
    }

    @Test
    void shouldGiveHigherScoreToBetterSuccessRate() {

        GatewayHealthSnapshot lowSuccess =
                new GatewayHealthSnapshot(
                        GatewayType.RAZORPAY,
                        80.0,
                        100.0,
                        CircuitBreakerState.CLOSED,
                        true
                );

        GatewayHealthSnapshot highSuccess =
                new GatewayHealthSnapshot(
                        GatewayType.RAZORPAY,
                        99.0,
                        100.0,
                        CircuitBreakerState.CLOSED,
                        true
                );

        GatewayScore score1 =
                calculator.calculateScore(
                        lowSuccess,
                        80.0
                );

        GatewayScore score2 =
                calculator.calculateScore(
                        highSuccess,
                        80.0
                );

        assertTrue(
                score2.getScore() > score1.getScore()
        );
    }

    @Test
    void shouldGiveHigherScoreToLowerLatency() {

        GatewayHealthSnapshot slow =
                new GatewayHealthSnapshot(
                        GatewayType.STRIPE,
                        95.0,
                        800.0,
                        CircuitBreakerState.CLOSED,
                        true
                );

        GatewayHealthSnapshot fast =
                new GatewayHealthSnapshot(
                        GatewayType.STRIPE,
                        95.0,
                        100.0,
                        CircuitBreakerState.CLOSED,
                        true
                );

        GatewayScore score1 =
                calculator.calculateScore(
                        slow,
                        80.0
                );

        GatewayScore score2 =
                calculator.calculateScore(
                        fast,
                        80.0
                );

        assertTrue(
                score2.getScore() > score1.getScore()
        );
    }

    @Test
    void shouldNeverProduceNegativeLatencyScore() {

        GatewayHealthSnapshot snapshot =
                new GatewayHealthSnapshot(
                        GatewayType.UPI,
                        90.0,
                        100000.0,
                        CircuitBreakerState.CLOSED,
                        true
                );

        GatewayScore score =
                calculator.calculateScore(
                        snapshot,
                        90.0
                );

        assertTrue(
                score.getLatencyScore() >= 0.0
        );
    }

    @Test
    void shouldHandleZeroSuccessRate() {

        GatewayHealthSnapshot snapshot =
                new GatewayHealthSnapshot(
                        GatewayType.UPI,
                        0.0,
                        100.0,
                        CircuitBreakerState.CLOSED,
                        true
                );

        GatewayScore score =
                calculator.calculateScore(
                        snapshot,
                        90.0
                );

        assertEquals(
                0.0,
                score.getSuccessRateScore(),
                0.0001
        );
    }

    @Test
    void shouldHandleZeroCostScore() {

        GatewayHealthSnapshot snapshot =
                new GatewayHealthSnapshot(
                        GatewayType.UPI,
                        90.0,
                        100.0,
                        CircuitBreakerState.CLOSED,
                        true
                );

        GatewayScore score =
                calculator.calculateScore(
                        snapshot,
                        0.0
                );

        assertEquals(
                0.0,
                score.getCostScore(),
                0.0001
        );
    }
}