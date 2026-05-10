package com.payflow.orchestration.exception;

import com.payflow.orchestration.model.TransactionState;

public class InvalidStateTransitionException extends RuntimeException {
    public InvalidStateTransitionException(TransactionState current, TransactionState target) {
        super(String.format("Invalid state transition from %s to %s", current, target));
    }
}