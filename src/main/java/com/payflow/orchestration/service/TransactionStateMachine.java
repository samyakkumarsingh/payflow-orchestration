package com.payflow.orchestration.service;

import com.payflow.orchestration.exception.InvalidStateTransitionException;
import com.payflow.orchestration.model.Transaction;
import com.payflow.orchestration.model.TransactionState;
import com.payflow.orchestration.model.TransactionStateLog;

import org.springframework.stereotype.Service;

import java.util.EnumMap;
import java.util.Map;
import java.util.Set;

@Service
public class TransactionStateMachine {

    // Rulebook of allowed state transitions
    private static final Map<TransactionState, Set<TransactionState>> ALLOWED_TRANSITIONS =
            new EnumMap<>(TransactionState.class);

    static {

        // CREATED
        ALLOWED_TRANSITIONS.put(TransactionState.CREATED, Set.of(
                TransactionState.ROUTE_SELECTED,
                TransactionState.ABANDONED
        ));

        // ROUTE_SELECTED
        ALLOWED_TRANSITIONS.put(TransactionState.ROUTE_SELECTED, Set.of(
                TransactionState.AUTH_INITIATED,
                TransactionState.FAILED
        ));

        // AUTH_INITIATED
        ALLOWED_TRANSITIONS.put(TransactionState.AUTH_INITIATED, Set.of(
                TransactionState.AUTHORISED,
                TransactionState.AUTH_FAILED,
                TransactionState.FAILED
        ));

        // AUTHORISED
        ALLOWED_TRANSITIONS.put(TransactionState.AUTHORISED, Set.of(
                TransactionState.CAPTURE_INITIATED,
                TransactionState.VOID_INITIATED,
                TransactionState.AUTH_EXPIRED
        ));

        // AUTH_FAILED
        ALLOWED_TRANSITIONS.put(TransactionState.AUTH_FAILED, Set.of(
                TransactionState.ROUTE_SELECTED,
                TransactionState.FAILED
        ));

        // AUTH_EXPIRED
        ALLOWED_TRANSITIONS.put(TransactionState.AUTH_EXPIRED, Set.of(
                TransactionState.FAILED
        ));

        // CAPTURE_INITIATED
        ALLOWED_TRANSITIONS.put(TransactionState.CAPTURE_INITIATED, Set.of(
                TransactionState.CAPTURED,
                TransactionState.PARTIALLY_CAPTURED,
                TransactionState.CAPTURE_FAILED
        ));

        // CAPTURE_FAILED
        ALLOWED_TRANSITIONS.put(TransactionState.CAPTURE_FAILED, Set.of(
                TransactionState.CAPTURE_INITIATED,
                TransactionState.VOID_INITIATED,
                TransactionState.FAILED
        ));

        // PARTIALLY_CAPTURED
        ALLOWED_TRANSITIONS.put(TransactionState.PARTIALLY_CAPTURED, Set.of(
                TransactionState.CAPTURE_INITIATED,
                TransactionState.REFUND_INITIATED,
                TransactionState.SETTLED
        ));

        // CAPTURED
        ALLOWED_TRANSITIONS.put(TransactionState.CAPTURED, Set.of(
                TransactionState.REFUND_INITIATED,
                TransactionState.SETTLED
        ));

        // REFUND_INITIATED
        ALLOWED_TRANSITIONS.put(TransactionState.REFUND_INITIATED, Set.of(
                TransactionState.REFUNDED,
                TransactionState.PARTIALLY_REFUNDED,
                TransactionState.REFUND_FAILED
        ));

        // PARTIALLY_REFUNDED
        ALLOWED_TRANSITIONS.put(TransactionState.PARTIALLY_REFUNDED, Set.of(
                TransactionState.REFUND_INITIATED,
                TransactionState.SETTLED
        ));

        // REFUND_FAILED
        ALLOWED_TRANSITIONS.put(TransactionState.REFUND_FAILED, Set.of(
                TransactionState.REFUND_INITIATED,
                TransactionState.FAILED
        ));

        // VOID_INITIATED
        ALLOWED_TRANSITIONS.put(TransactionState.VOID_INITIATED, Set.of(
                TransactionState.FAILED
        ));

        // Terminal States
        ALLOWED_TRANSITIONS.put(TransactionState.REFUNDED, Set.of());
        ALLOWED_TRANSITIONS.put(TransactionState.SETTLED, Set.of());
        ALLOWED_TRANSITIONS.put(TransactionState.FAILED, Set.of());
        ALLOWED_TRANSITIONS.put(TransactionState.ABANDONED, Set.of());
    }

    /**
     * Validates and performs a state transition.
     */
    public TransactionStateLog transition(
            Transaction transaction,
            TransactionState targetState,
            String reason
    ) {

        TransactionState currentState = transaction.getState();

        // Validate transition
        Set<TransactionState> allowedNextStates =
                ALLOWED_TRANSITIONS.getOrDefault(currentState, Set.of());

        if (!allowedNextStates.contains(targetState)) {
            throw new InvalidStateTransitionException(currentState, targetState);
        }

        // Perform transition
        transaction.setState(targetState);

        // Generate immutable audit log
        return new TransactionStateLog(
                transaction,
                currentState,
                targetState,
                reason
        );
    }
}