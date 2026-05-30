package com.payflow.orchestration.service.gateway.health;

import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

class CircuitBreakerTest {

    @Test
    void shouldStartInClosedState() {

        CircuitBreaker breaker =
                new CircuitBreaker(
                        3,
                        Duration.ofSeconds(30),
                        2
                );

        assertEquals(
                CircuitBreakerState.CLOSED,
                breaker.getState()
        );
    }

    @Test
    void shouldAllowRequestsWhenClosed() {

        CircuitBreaker breaker =
                new CircuitBreaker(
                        3,
                        Duration.ofSeconds(30),
                        2
                );

        assertTrue(
                breaker.allowRequest()
        );
    }

    @Test
    void shouldOpenAfterFailureThresholdReached() {

        CircuitBreaker breaker =
                new CircuitBreaker(
                        3,
                        Duration.ofSeconds(30),
                        2
                );

        breaker.recordFailure();
        breaker.recordFailure();
        breaker.recordFailure();

        assertEquals(
                CircuitBreakerState.OPEN,
                breaker.getState()
        );
    }

    @Test
    void shouldDenyRequestsWhenOpen() {

        CircuitBreaker breaker =
                new CircuitBreaker(
                        1,
                        Duration.ofSeconds(30),
                        2
                );

        breaker.recordFailure();

        assertFalse(
                breaker.allowRequest()
        );
    }

    @Test
    void shouldRemainClosedBelowFailureThreshold() {

        CircuitBreaker breaker =
                new CircuitBreaker(
                        3,
                        Duration.ofSeconds(30),
                        2
                );

        breaker.recordFailure();
        breaker.recordFailure();

        assertEquals(
                CircuitBreakerState.CLOSED,
                breaker.getState()
        );
    }

    @Test
    void shouldResetFailureCountAfterSuccess() {

        CircuitBreaker breaker =
                new CircuitBreaker(
                        3,
                        Duration.ofSeconds(30),
                        2
                );

        breaker.recordFailure();
        breaker.recordSuccess();

        assertEquals(
                CircuitBreakerState.CLOSED,
                breaker.getState()
        );
    }

    @Test
    void shouldNotOpenAfterSingleFailureWhenThresholdHigher() {

        CircuitBreaker breaker =
                new CircuitBreaker(
                        5,
                        Duration.ofSeconds(30),
                        2
                );

        breaker.recordFailure();

        assertEquals(
                CircuitBreakerState.CLOSED,
                breaker.getState()
        );
    }

    @Test
    void shouldHandleMultipleSuccesses() {

        CircuitBreaker breaker =
                new CircuitBreaker(
                        3,
                        Duration.ofSeconds(30),
                        2
                );

        breaker.recordSuccess();
        breaker.recordSuccess();
        breaker.recordSuccess();

        assertEquals(
                CircuitBreakerState.CLOSED,
                breaker.getState()
        );
    }

    @Test
    void shouldStayOpenAfterThresholdExceeded() {

        CircuitBreaker breaker =
                new CircuitBreaker(
                        2,
                        Duration.ofSeconds(30),
                        2
                );

        breaker.recordFailure();
        breaker.recordFailure();

        assertEquals(
                CircuitBreakerState.OPEN,
                breaker.getState()
        );
    }

    @Test
    void shouldAllowStateInspection() {

        CircuitBreaker breaker =
                new CircuitBreaker(
                        3,
                        Duration.ofSeconds(30),
                        2
                );

        assertNotNull(
                breaker.getState()
        );
    }
}