package com.payflow.orchestration.exception;

/**
 * Thrown when no gateway is available
 * for routing.
 */
public class NoAvailableGatewayException
        extends RuntimeException {

    public NoAvailableGatewayException(
            String message
    ) {
        super(message);
    }
}