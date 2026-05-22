package com.payflow.orchestration.gateway.simulation;

public enum GatewaySimulationType {

    /**
     * Gateway successfully authorizes the payment.
     */
    SUCCESS,

    /**
     * Gateway declines the payment.
     * Example:
     * insufficient funds,
     * invalid card,
     * risk rejection
     */
    DECLINE,

    /**
     * Gateway takes too long to respond.
     */
    TIMEOUT,

    /**
     * Gateway returns internal server error (5xx).
     */
    ERROR,

    /**
     * Gateway rejects due to rate limiting.
     */
    RATE_LIMIT
}
