package com.payflow.orchestration.config;

/**
 * Centralized routing and gateway health constants.
 *
 * Keeps orchestration tuning values isolated from business logic.
 */
public final class RoutingConstants {

    private RoutingConstants() {
    }

    /**
     * Number of consecutive failures before breaker opens.
     */
    public static final int DEFAULT_FAILURE_THRESHOLD = 3;

    /**
     * Cooldown duration before OPEN breaker moves to HALF_OPEN.
     */
    public static final int DEFAULT_OPEN_TIMEOUT_SECONDS = 30;

    /**
     * Successful HALF_OPEN requests required to close breaker.
     */
    public static final int DEFAULT_HALF_OPEN_SUCCESS_THRESHOLD = 2;

    /**
     * Default routing score weights.
     */
    public static final double SUCCESS_RATE_WEIGHT = 0.50;

    public static final double LATENCY_WEIGHT = 0.30;

    public static final double COST_WEIGHT = 0.20;

    /**
     * Maximum latency considered healthy for normalization.
     */
    public static final long MAX_HEALTHY_LATENCY_MS = 3000L;

    /**
     * Maximum failover attempts during orchestration.
     */
    public static final int MAX_FAILOVER_ATTEMPTS = 3;
}