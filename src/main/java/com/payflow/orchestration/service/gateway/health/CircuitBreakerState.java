package com.payflow.orchestration.service.gateway.health;

/**
 * Represents the operational state of a gateway circuit breaker.
 *
 * CLOSED:
 * Gateway is healthy.
 * Requests are allowed normally.
 *
 * OPEN:
 * Gateway is considered unhealthy.
 * Requests are blocked temporarily.
 *
 * HALF_OPEN:
 * Gateway is being tested for recovery.
 * Limited requests are allowed.
 */
public enum CircuitBreakerState {

    CLOSED,

    OPEN,

    HALF_OPEN
}