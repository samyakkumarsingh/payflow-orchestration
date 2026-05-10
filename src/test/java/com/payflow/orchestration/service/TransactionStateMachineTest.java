package com.payflow.orchestration.service;

import com.payflow.orchestration.exception.InvalidStateTransitionException;
import com.payflow.orchestration.model.Transaction;
import com.payflow.orchestration.model.TransactionState;
import com.payflow.orchestration.model.TransactionStateLog;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TransactionStateMachineTest {

    private TransactionStateMachine stateMachine;
    private Transaction transaction;

    @BeforeEach
    void setUp() {
        stateMachine = new TransactionStateMachine();

        transaction = new Transaction();
        transaction.setState(TransactionState.CREATED);
    }

    // =====================================================
    // VALID TRANSITION TESTS
    // =====================================================

    @Test
    void testValidTransition_CreatedToRouteSelected() {
        TransactionStateLog log = stateMachine.transition(
                transaction,
                TransactionState.ROUTE_SELECTED,
                "Gateway selected"
        );

        assertEquals(TransactionState.ROUTE_SELECTED, transaction.getState());
        assertNotNull(log);
        assertEquals(TransactionState.CREATED, log.getFromState());
        assertEquals(TransactionState.ROUTE_SELECTED, log.getToState());
    }

    @Test
    void testValidTransition_CreatedToAbandoned() {
        stateMachine.transition(
                transaction,
                TransactionState.ABANDONED,
                "User closed checkout"
        );

        assertEquals(TransactionState.ABANDONED, transaction.getState());
    }

    @Test
    void testValidTransition_RouteSelectedToAuthInitiated() {
        transaction.setState(TransactionState.ROUTE_SELECTED);

        stateMachine.transition(
                transaction,
                TransactionState.AUTH_INITIATED,
                "Gateway auth request started"
        );

        assertEquals(TransactionState.AUTH_INITIATED, transaction.getState());
    }

    @Test
    void testValidTransition_AuthInitiatedToAuthorised() {
        transaction.setState(TransactionState.AUTH_INITIATED);

        stateMachine.transition(
                transaction,
                TransactionState.AUTHORISED,
                "Auth successful"
        );

        assertEquals(TransactionState.AUTHORISED, transaction.getState());
    }

    @Test
    void testValidTransition_AuthInitiatedToAuthFailed() {
        transaction.setState(TransactionState.AUTH_INITIATED);

        stateMachine.transition(
                transaction,
                TransactionState.AUTH_FAILED,
                "Card declined"
        );

        assertEquals(TransactionState.AUTH_FAILED, transaction.getState());
    }

    @Test
    void testValidTransition_AuthFailedToRouteSelected() {
        transaction.setState(TransactionState.AUTH_FAILED);

        stateMachine.transition(
                transaction,
                TransactionState.ROUTE_SELECTED,
                "Retry another gateway"
        );

        assertEquals(TransactionState.ROUTE_SELECTED, transaction.getState());
    }

    @Test
    void testValidTransition_AuthorisedToCaptureInitiated() {
        transaction.setState(TransactionState.AUTHORISED);

        stateMachine.transition(
                transaction,
                TransactionState.CAPTURE_INITIATED,
                "Capture started"
        );

        assertEquals(TransactionState.CAPTURE_INITIATED, transaction.getState());
    }

    @Test
    void testValidTransition_AuthorisedToVoidInitiated() {
        transaction.setState(TransactionState.AUTHORISED);

        stateMachine.transition(
                transaction,
                TransactionState.VOID_INITIATED,
                "Void initiated"
        );

        assertEquals(TransactionState.VOID_INITIATED, transaction.getState());
    }

    @Test
    void testValidTransition_AuthorisedToAuthExpired() {
        transaction.setState(TransactionState.AUTHORISED);

        stateMachine.transition(
                transaction,
                TransactionState.AUTH_EXPIRED,
                "Hold expired"
        );

        assertEquals(TransactionState.AUTH_EXPIRED, transaction.getState());
    }

    @Test
    void testValidTransition_CaptureInitiatedToCaptured() {
        transaction.setState(TransactionState.CAPTURE_INITIATED);

        stateMachine.transition(
                transaction,
                TransactionState.CAPTURED,
                "Capture success"
        );

        assertEquals(TransactionState.CAPTURED, transaction.getState());
    }

    @Test
    void testValidTransition_CaptureInitiatedToPartiallyCaptured() {
        transaction.setState(TransactionState.CAPTURE_INITIATED);

        stateMachine.transition(
                transaction,
                TransactionState.PARTIALLY_CAPTURED,
                "Partial capture"
        );

        assertEquals(TransactionState.PARTIALLY_CAPTURED, transaction.getState());
    }

    @Test
    void testValidTransition_CaptureInitiatedToCaptureFailed() {
        transaction.setState(TransactionState.CAPTURE_INITIATED);

        stateMachine.transition(
                transaction,
                TransactionState.CAPTURE_FAILED,
                "Capture failed"
        );

        assertEquals(TransactionState.CAPTURE_FAILED, transaction.getState());
    }

    @Test
    void testValidTransition_CaptureFailedToCaptureInitiated() {
        transaction.setState(TransactionState.CAPTURE_FAILED);

        stateMachine.transition(
                transaction,
                TransactionState.CAPTURE_INITIATED,
                "Retry capture"
        );

        assertEquals(TransactionState.CAPTURE_INITIATED, transaction.getState());
    }

    @Test
    void testValidTransition_CapturedToRefundInitiated() {
        transaction.setState(TransactionState.CAPTURED);

        stateMachine.transition(
                transaction,
                TransactionState.REFUND_INITIATED,
                "Refund started"
        );

        assertEquals(TransactionState.REFUND_INITIATED, transaction.getState());
    }

    @Test
    void testValidTransition_CapturedToSettled() {
        transaction.setState(TransactionState.CAPTURED);

        stateMachine.transition(
                transaction,
                TransactionState.SETTLED,
                "Settlement complete"
        );

        assertEquals(TransactionState.SETTLED, transaction.getState());
    }

    @Test
    void testValidTransition_RefundInitiatedToRefunded() {
        transaction.setState(TransactionState.REFUND_INITIATED);

        stateMachine.transition(
                transaction,
                TransactionState.REFUNDED,
                "Refund success"
        );

        assertEquals(TransactionState.REFUNDED, transaction.getState());
    }

    @Test
    void testValidTransition_RefundInitiatedToPartiallyRefunded() {
        transaction.setState(TransactionState.REFUND_INITIATED);

        stateMachine.transition(
                transaction,
                TransactionState.PARTIALLY_REFUNDED,
                "Partial refund"
        );

        assertEquals(TransactionState.PARTIALLY_REFUNDED, transaction.getState());
    }

    @Test
    void testValidTransition_RefundInitiatedToRefundFailed() {
        transaction.setState(TransactionState.REFUND_INITIATED);

        stateMachine.transition(
                transaction,
                TransactionState.REFUND_FAILED,
                "Refund gateway error"
        );

        assertEquals(TransactionState.REFUND_FAILED, transaction.getState());
    }

    @Test
    void testValidTransition_RefundFailedToRefundInitiated() {
        transaction.setState(TransactionState.REFUND_FAILED);

        stateMachine.transition(
                transaction,
                TransactionState.REFUND_INITIATED,
                "Retry refund"
        );

        assertEquals(TransactionState.REFUND_INITIATED, transaction.getState());
    }

    @Test
    void testValidTransition_PartiallyCapturedToSettled() {
        transaction.setState(TransactionState.PARTIALLY_CAPTURED);

        stateMachine.transition(
                transaction,
                TransactionState.SETTLED,
                "Settlement complete"
        );

        assertEquals(TransactionState.SETTLED, transaction.getState());
    }

    // =====================================================
    // INVALID TRANSITION TESTS
    // =====================================================

    @Test
    void testInvalidTransition_CreatedToCaptured() {

        InvalidStateTransitionException exception = assertThrows(
                InvalidStateTransitionException.class,
                () -> stateMachine.transition(
                        transaction,
                        TransactionState.CAPTURED,
                        "Skipping auth"
                )
        );

        assertEquals(TransactionState.CREATED, transaction.getState());

        assertTrue(exception.getMessage()
                .contains("Invalid state transition from CREATED to CAPTURED"));
    }

    @Test
    void testInvalidTransition_CreatedToRefunded() {
        assertThrows(
                InvalidStateTransitionException.class,
                () -> stateMachine.transition(
                        transaction,
                        TransactionState.REFUNDED,
                        "Invalid refund"
                )
        );
    }

    @Test
    void testInvalidTransition_RouteSelectedToCaptured() {
        transaction.setState(TransactionState.ROUTE_SELECTED);

        assertThrows(
                InvalidStateTransitionException.class,
                () -> stateMachine.transition(
                        transaction,
                        TransactionState.CAPTURED,
                        "Skipping auth"
                )
        );
    }

    @Test
    void testInvalidTransition_AuthInitiatedToCaptured() {
        transaction.setState(TransactionState.AUTH_INITIATED);

        assertThrows(
                InvalidStateTransitionException.class,
                () -> stateMachine.transition(
                        transaction,
                        TransactionState.CAPTURED,
                        "Skipping auth result"
                )
        );
    }

    @Test
    void testInvalidTransition_AuthFailedToCaptured() {
        transaction.setState(TransactionState.AUTH_FAILED);

        assertThrows(
                InvalidStateTransitionException.class,
                () -> stateMachine.transition(
                        transaction,
                        TransactionState.CAPTURED,
                        "Invalid capture"
                )
        );
    }

    @Test
    void testInvalidTransition_AuthorisedToRefunded() {
        transaction.setState(TransactionState.AUTHORISED);

        assertThrows(
                InvalidStateTransitionException.class,
                () -> stateMachine.transition(
                        transaction,
                        TransactionState.REFUNDED,
                        "Cannot refund before capture"
                )
        );
    }

    @Test
    void testInvalidTransition_CaptureInitiatedToRefunded() {
        transaction.setState(TransactionState.CAPTURE_INITIATED);

        assertThrows(
                InvalidStateTransitionException.class,
                () -> stateMachine.transition(
                        transaction,
                        TransactionState.REFUNDED,
                        "Refund before capture complete"
                )
        );
    }

    @Test
    void testInvalidTransition_CapturedToAuthorised() {
        transaction.setState(TransactionState.CAPTURED);

        assertThrows(
                InvalidStateTransitionException.class,
                () -> stateMachine.transition(
                        transaction,
                        TransactionState.AUTHORISED,
                        "Rollback not allowed"
                )
        );
    }

    @Test
    void testInvalidTransition_RefundedToCaptured() {
        transaction.setState(TransactionState.REFUNDED);

        assertThrows(
                InvalidStateTransitionException.class,
                () -> stateMachine.transition(
                        transaction,
                        TransactionState.CAPTURED,
                        "Terminal state violation"
                )
        );
    }

    @Test
    void testInvalidTransition_FailedToCreated() {
        transaction.setState(TransactionState.FAILED);

        assertThrows(
                InvalidStateTransitionException.class,
                () -> stateMachine.transition(
                        transaction,
                        TransactionState.CREATED,
                        "Terminal state violation"
                )
        );
    }

    @Test
    void testInvalidTransition_SettledToAuthorised() {
        transaction.setState(TransactionState.SETTLED);

        assertThrows(
                InvalidStateTransitionException.class,
                () -> stateMachine.transition(
                        transaction,
                        TransactionState.AUTHORISED,
                        "Settlement is terminal"
                )
        );
    }

    @Test
    void testInvalidTransition_AbandonedToRouteSelected() {
        transaction.setState(TransactionState.ABANDONED);

        assertThrows(
                InvalidStateTransitionException.class,
                () -> stateMachine.transition(
                        transaction,
                        TransactionState.ROUTE_SELECTED,
                        "Abandoned is terminal"
                )
        );
    }

    @Test
    void testInvalidTransition_RefundFailedToCaptured() {
        transaction.setState(TransactionState.REFUND_FAILED);

        assertThrows(
                InvalidStateTransitionException.class,
                () -> stateMachine.transition(
                        transaction,
                        TransactionState.CAPTURED,
                        "Invalid recovery"
                )
        );
    }

    @Test
    void testInvalidTransition_PartiallyCapturedToAuthorised() {
        transaction.setState(TransactionState.PARTIALLY_CAPTURED);

        assertThrows(
                InvalidStateTransitionException.class,
                () -> stateMachine.transition(
                        transaction,
                        TransactionState.AUTHORISED,
                        "Cannot move backward"
                )
        );
    }

    @Test
    void testInvalidTransition_RefundInitiatedToAuthorised() {
        transaction.setState(TransactionState.REFUND_INITIATED);

        assertThrows(
                InvalidStateTransitionException.class,
                () -> stateMachine.transition(
                        transaction,
                        TransactionState.AUTHORISED,
                        "Invalid rollback"
                )
        );
    }
}