package com.payflow.orchestration.service.gateway;

import com.payflow.orchestration.gateway.GatewayResponse;
import com.payflow.orchestration.gateway.GatewayResponseStatus;
import com.payflow.orchestration.gateway.PaymentGateway;
import com.payflow.orchestration.gateway.simulation.GatewaySimulationConfig;
import com.payflow.orchestration.model.Transaction;
import com.payflow.orchestration.model.TransactionState;
import com.payflow.orchestration.model.TransactionStateLog;
import com.payflow.orchestration.service.TransactionStateMachine;
import org.springframework.stereotype.Service;

@Service
public class GatewayOrchestrationService {

    private final TransactionStateMachine stateMachine;

    public GatewayOrchestrationService(
            TransactionStateMachine stateMachine
    ) {
        this.stateMachine = stateMachine;
    }

    /**
     * Executes gateway authorization flow and applies state transitions.
     */
    public TransactionStateLog processAuthorization(
            Transaction transaction,
            PaymentGateway gateway,
            GatewaySimulationConfig simulationConfig
    ) {

        // Step 1: Move transaction into AUTH_INITIATED
        stateMachine.transition(
                transaction,
                TransactionState.AUTH_INITIATED,
                "Authorization initiated via " + gateway.getGatewayType()
        );

        // Step 2: Execute gateway simulation
        GatewayResponse response = gateway.processPayment(
                transaction.getAmount(),
                transaction.getCurrency(),
                simulationConfig
        );

        // Step 3: Interpret gateway response
        TransactionState targetState = mapGatewayResponseToState(
                response.getStatus()
        );

        // Step 4: Apply final business state transition
        return stateMachine.transition(
                transaction,
                targetState,
                response.getMessage()
        );
    }

    /**
     * Maps normalized gateway responses into transaction business states.
     */
    private TransactionState mapGatewayResponseToState(
            GatewayResponseStatus status
    ) {

        return switch (status) {

            case SUCCESS -> TransactionState.AUTHORISED;

            case DECLINED,
                 TIMEOUT,
                 ERROR,
                 RATE_LIMITED -> TransactionState.AUTH_FAILED;
        };
    }
}