package com.payflow.orchestration.service.routing;

import com.payflow.orchestration.exception.NoAvailableGatewayException;
import com.payflow.orchestration.gateway.GatewayType;
import com.payflow.orchestration.service.gateway.health.CircuitBreakerState;
import com.payflow.orchestration.service.gateway.health.GatewayHealthSnapshot;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

class GatewayRouterTest {

    @Test
    void shouldSelectGatewayWhenOneGatewayAvailable() {

        GatewayHealthMetricsService metricsService =
                Mockito.mock(
                        GatewayHealthMetricsService.class
                );

        RoutingScoreCalculator calculator =
                new RoutingScoreCalculator();

        Mockito.when(
                metricsService.getSnapshot(
                        GatewayType.RAZORPAY
                )
        ).thenReturn(
                new GatewayHealthSnapshot(
                        GatewayType.RAZORPAY,
                        99.0,
                        100.0,
                        CircuitBreakerState.CLOSED,
                        true
                )
        );

        Mockito.when(
                metricsService.getSnapshot(
                        GatewayType.STRIPE
                )
        ).thenReturn(
                new GatewayHealthSnapshot(
                        GatewayType.STRIPE,
                        10.0,
                        1000.0,
                        CircuitBreakerState.OPEN,
                        false
                )
        );

        Mockito.when(
                metricsService.getSnapshot(
                        GatewayType.PAYU
                )
        ).thenReturn(
                new GatewayHealthSnapshot(
                        GatewayType.PAYU,
                        10.0,
                        1000.0,
                        CircuitBreakerState.OPEN,
                        false
                )
        );

        Mockito.when(
                metricsService.getSnapshot(
                        GatewayType.UPI
                )
        ).thenReturn(
                new GatewayHealthSnapshot(
                        GatewayType.UPI,
                        10.0,
                        1000.0,
                        CircuitBreakerState.OPEN,
                        false
                )
        );

        GatewayRouter router =
                new GatewayRouter(
                        metricsService,
                        calculator
                );

        GatewayType selected =
                router.selectGateway();

        assertEquals(
                GatewayType.RAZORPAY,
                selected
        );
    }

    @Test
    void shouldThrowExceptionWhenAllGatewaysOpen() {

        GatewayHealthMetricsService metricsService =
                Mockito.mock(
                        GatewayHealthMetricsService.class
                );

        RoutingScoreCalculator calculator =
                new RoutingScoreCalculator();

        for (GatewayType gateway : GatewayType.values()) {

            Mockito.when(
                    metricsService.getSnapshot(
                            gateway
                    )
            ).thenReturn(
                    new GatewayHealthSnapshot(
                            gateway,
                            50.0,
                            500.0,
                            CircuitBreakerState.OPEN,
                            false
                    )
            );
        }

        GatewayRouter router =
                new GatewayRouter(
                        metricsService,
                        calculator
                );

        assertThrows(
                NoAvailableGatewayException.class,
                router::selectGateway
        );
    }

    @Test
    void shouldPreferHigherScoringGateway() {

        GatewayHealthMetricsService metricsService =
                Mockito.mock(
                        GatewayHealthMetricsService.class
                );

        RoutingScoreCalculator calculator =
                new RoutingScoreCalculator();

        Mockito.when(
                metricsService.getSnapshot(
                        GatewayType.RAZORPAY
                )
        ).thenReturn(
                new GatewayHealthSnapshot(
                        GatewayType.RAZORPAY,
                        99.0,
                        100.0,
                        CircuitBreakerState.CLOSED,
                        true
                )
        );

        Mockito.when(
                metricsService.getSnapshot(
                        GatewayType.STRIPE
                )
        ).thenReturn(
                new GatewayHealthSnapshot(
                        GatewayType.STRIPE,
                        80.0,
                        700.0,
                        CircuitBreakerState.CLOSED,
                        true
                )
        );

        Mockito.when(
                metricsService.getSnapshot(
                        GatewayType.PAYU
                )
        ).thenReturn(
                new GatewayHealthSnapshot(
                        GatewayType.PAYU,
                        75.0,
                        800.0,
                        CircuitBreakerState.CLOSED,
                        true
                )
        );

        Mockito.when(
                metricsService.getSnapshot(
                        GatewayType.UPI
                )
        ).thenReturn(
                new GatewayHealthSnapshot(
                        GatewayType.UPI,
                        70.0,
                        900.0,
                        CircuitBreakerState.CLOSED,
                        true
                )
        );

        GatewayRouter router =
                new GatewayRouter(
                        metricsService,
                        calculator
                );

        GatewayType selected =
                router.selectGateway();

        assertEquals(
                GatewayType.RAZORPAY,
                selected
        );
    }

    @Test
    void shouldIgnoreOpenCircuitGateways() {

        GatewayHealthMetricsService metricsService =
                Mockito.mock(
                        GatewayHealthMetricsService.class
                );

        RoutingScoreCalculator calculator =
                new RoutingScoreCalculator();

        Mockito.when(
                metricsService.getSnapshot(
                        GatewayType.RAZORPAY
                )
        ).thenReturn(
                new GatewayHealthSnapshot(
                        GatewayType.RAZORPAY,
                        99.0,
                        50.0,
                        CircuitBreakerState.OPEN,
                        false
                )
        );

        Mockito.when(
                metricsService.getSnapshot(
                        GatewayType.STRIPE
                )
        ).thenReturn(
                new GatewayHealthSnapshot(
                        GatewayType.STRIPE,
                        90.0,
                        150.0,
                        CircuitBreakerState.CLOSED,
                        true
                )
        );

        Mockito.when(
                metricsService.getSnapshot(
                        GatewayType.PAYU
                )
        ).thenReturn(
                new GatewayHealthSnapshot(
                        GatewayType.PAYU,
                        85.0,
                        200.0,
                        CircuitBreakerState.CLOSED,
                        true
                )
        );

        Mockito.when(
                metricsService.getSnapshot(
                        GatewayType.UPI
                )
        ).thenReturn(
                new GatewayHealthSnapshot(
                        GatewayType.UPI,
                        80.0,
                        300.0,
                        CircuitBreakerState.CLOSED,
                        true
                )
        );

        GatewayRouter router =
                new GatewayRouter(
                        metricsService,
                        calculator
                );

        GatewayType selected =
                router.selectGateway();

        assertNotEquals(
                GatewayType.RAZORPAY,
                selected
        );
    }
}