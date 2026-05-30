package com.payflow.orchestration.service.gateway;

import com.payflow.orchestration.gateway.razorpay.RazorpayAdapter;
import com.payflow.orchestration.gateway.simulation.GatewaySimulationConfig;
import com.payflow.orchestration.gateway.simulation.GatewaySimulationType;
import com.payflow.orchestration.model.Transaction;
import com.payflow.orchestration.model.TransactionState;
import com.payflow.orchestration.model.TransactionStateLog;
import com.payflow.orchestration.service.TransactionStateMachine;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GatewayOrchestrationServiceTest {

    private TransactionStateMachine stateMachine;

    private GatewayOrchestrationService orchestrationService;

    private RazorpayAdapter razorpayAdapter;

    private Transaction transaction;

    @BeforeEach
    void setUp() {

        stateMachine = new TransactionStateMachine();

        orchestrationService = new GatewayOrchestrationService(
                stateMachine
        );

        razorpayAdapter = new RazorpayAdapter();

        transaction = new Transaction();

        transaction.setAmount(5000L);

        transaction.setCurrency("INR");

        transaction.setState(TransactionState.CREATED);

        // Simulate routing engine selecting gateway
        stateMachine.transition(
                transaction,
                TransactionState.ROUTE_SELECTED,
                "Gateway selected by routing engine"
        );
    }

    @Test
    void testSuccessfulAuthorizationFlow() {

        // Arrange
        GatewaySimulationConfig simulationConfig =
                new GatewaySimulationConfig(
                        GatewaySimulationType.SUCCESS,
                        0L
                );

        // Act
        TransactionStateLog log =
                orchestrationService.processAuthorization(
                        transaction,
                        razorpayAdapter,
                        simulationConfig
                );

        // Assert final transaction state
        assertEquals(
                TransactionState.AUTHORISED,
                transaction.getState()
        );

        // Assert audit log
        assertNotNull(log);

        assertEquals(
                TransactionState.AUTH_INITIATED,
                log.getFromState()
        );

        assertEquals(
                TransactionState.AUTHORISED,
                log.getToState()
        );

        assertEquals(
                "Payment authorised successfully",
                log.getReason()
        );
    }

    @Test
    void testDeclinedAuthorizationFlow() {

        // Arrange
        GatewaySimulationConfig simulationConfig =
                new GatewaySimulationConfig(
                        GatewaySimulationType.DECLINE,
                        0L
                );

        // Act
        TransactionStateLog log =
                orchestrationService.processAuthorization(
                        transaction,
                        razorpayAdapter,
                        simulationConfig
                );

        // Assert final transaction state
        assertEquals(
                TransactionState.AUTH_FAILED,
                transaction.getState()
        );

        // Assert audit log
        assertNotNull(log);

        assertEquals(
                TransactionState.AUTH_INITIATED,
                log.getFromState()
        );

        assertEquals(
                TransactionState.AUTH_FAILED,
                log.getToState()
        );

        assertEquals(
                "Payment declined by gateway",
                log.getReason()
        );
    }

    @Test
    void testTimeoutAuthorizationFlow() {

        // Arrange
        GatewaySimulationConfig simulationConfig =
                new GatewaySimulationConfig(
                        GatewaySimulationType.TIMEOUT,
                        0L
                );

        // Act
        TransactionStateLog log =
                orchestrationService.processAuthorization(
                        transaction,
                        razorpayAdapter,
                        simulationConfig
                );

        // Assert final transaction state
        assertEquals(
                TransactionState.AUTH_FAILED,
                transaction.getState()
        );

        // Assert audit log
        assertNotNull(log);

        assertEquals(
                TransactionState.AUTH_INITIATED,
                log.getFromState()
        );

        assertEquals(
                TransactionState.AUTH_FAILED,
                log.getToState()
        );

        assertEquals(
                "Gateway timeout occurred",
                log.getReason()
        );
    }

    @Test
    void testErrorAuthorizationFlow() {

        // Arrange
        GatewaySimulationConfig simulationConfig =
                new GatewaySimulationConfig(
                        GatewaySimulationType.ERROR,
                        0L
                );

        // Act
        TransactionStateLog log =
                orchestrationService.processAuthorization(
                        transaction,
                        razorpayAdapter,
                        simulationConfig
                );

        // Assert final transaction state
        assertEquals(
                TransactionState.AUTH_FAILED,
                transaction.getState()
        );

        // Assert audit log
        assertNotNull(log);

        assertEquals(
                TransactionState.AUTH_INITIATED,
                log.getFromState()
        );

        assertEquals(
                TransactionState.AUTH_FAILED,
                log.getToState()
        );

        assertEquals(
                "Gateway internal error",
                log.getReason()
        );
    }

    @Test
    void testRateLimitAuthorizationFlow() {

        // Arrange
        GatewaySimulationConfig simulationConfig =
                new GatewaySimulationConfig(
                        GatewaySimulationType.RATE_LIMIT,
                        0L
                );

        // Act
        TransactionStateLog log =
                orchestrationService.processAuthorization(
                        transaction,
                        razorpayAdapter,
                        simulationConfig
                );

        // Assert final transaction state
        assertEquals(
                TransactionState.AUTH_FAILED,
                transaction.getState()
        );

        // Assert audit log
        assertNotNull(log);

        assertEquals(
                TransactionState.AUTH_INITIATED,
                log.getFromState()
        );

        assertEquals(
                TransactionState.AUTH_FAILED,
                log.getToState()
        );

        assertEquals(
                "Gateway rate limit exceeded",
                log.getReason()
        );
    }
}