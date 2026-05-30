package com.payflow.orchestration.service.gateway.health;

import java.time.Duration;
import java.time.Instant;

/**
 * In-memory circuit breaker implementation for gateway protection.
 *
 * Responsibilities:
 * - Track gateway failures
 * - Open breaker after threshold exceeded
 * - Block requests during unhealthy period
 * - Transition to HALF_OPEN after cooldown
 * - Recover gateway after successful trial requests
 *
 * This implementation is intentionally deterministic and synchronous.
 */
public class CircuitBreaker {

    /**
     * Current breaker state.
     */
    private CircuitBreakerState state = CircuitBreakerState.CLOSED;

    /**
     * Consecutive failure counter.
     */
    private int failureCount = 0;

    /**
     * Number of successful HALF_OPEN requests.
     */
    private int halfOpenSuccessCount = 0;

    /**
     * Maximum failures before breaker opens.
     */
    private final int failureThreshold;

    /**
     * Cooldown duration before HALF_OPEN transition.
     */
    private final Duration openStateDuration;

    /**
     * Successful HALF_OPEN requests required to close breaker.
     */
    private final int halfOpenSuccessThreshold;

    /**
     * Timestamp when breaker entered OPEN state.
     */
    private Instant openedAt;

    public CircuitBreaker(
            int failureThreshold,
            Duration openStateDuration,
            int halfOpenSuccessThreshold
    ) {
        this.failureThreshold = failureThreshold;
        this.openStateDuration = openStateDuration;
        this.halfOpenSuccessThreshold = halfOpenSuccessThreshold;
    }

    /**
     * Determines whether request execution is currently allowed.
     */
    public synchronized boolean allowRequest() {

        if (state == CircuitBreakerState.CLOSED) {
            return true;
        }

        if (state == CircuitBreakerState.OPEN) {

            if (isCooldownComplete()) {

                transitionToHalfOpen();

                return true;
            }

            return false;
        }

        // HALF_OPEN
        return true;
    }

    /**
     * Records successful gateway execution.
     */
    public synchronized void recordSuccess() {

        if (state == CircuitBreakerState.CLOSED) {

            resetFailures();

            return;
        }

        if (state == CircuitBreakerState.HALF_OPEN) {

            halfOpenSuccessCount++;

            if (halfOpenSuccessCount >= halfOpenSuccessThreshold) {

                transitionToClosed();
            }
        }
    }

    /**
     * Records failed gateway execution.
     */
    public synchronized void recordFailure() {

        if (state == CircuitBreakerState.HALF_OPEN) {

            transitionToOpen();

            return;
        }

        failureCount++;

        if (failureCount >= failureThreshold) {

            transitionToOpen();
        }
    }

    /**
     * Returns current breaker state.
     */
    public synchronized CircuitBreakerState getState() {
        return state;
    }

    /**
     * Returns current failure count.
     */
    public synchronized int getFailureCount() {
        return failureCount;
    }

    /**
     * Returns timestamp when breaker opened.
     */
    public synchronized Instant getOpenedAt() {
        return openedAt;
    }

    /**
     * Checks whether OPEN cooldown period has elapsed.
     */
    private boolean isCooldownComplete() {

        if (openedAt == null) {
            return false;
        }

        Duration elapsed =
                Duration.between(openedAt, Instant.now());

        return elapsed.compareTo(openStateDuration) >= 0;
    }

    /**
     * Transitions breaker into OPEN state.
     */
    private void transitionToOpen() {

        state = CircuitBreakerState.OPEN;

        openedAt = Instant.now();

        halfOpenSuccessCount = 0;
    }

    /**
     * Transitions breaker into HALF_OPEN state.
     */
    private void transitionToHalfOpen() {

        state = CircuitBreakerState.HALF_OPEN;

        halfOpenSuccessCount = 0;
    }

    /**
     * Transitions breaker into CLOSED state.
     */
    private void transitionToClosed() {

        state = CircuitBreakerState.CLOSED;

        resetFailures();

        openedAt = null;

        halfOpenSuccessCount = 0;
    }

    /**
     * Resets failure counters.
     */
    private void resetFailures() {
        failureCount = 0;
    }
}