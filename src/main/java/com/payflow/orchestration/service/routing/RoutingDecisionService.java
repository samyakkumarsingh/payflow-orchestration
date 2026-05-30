package com.payflow.orchestration.service.routing;

import com.payflow.orchestration.model.GatewayScore;
import com.payflow.orchestration.model.RoutingDecision;
import com.payflow.orchestration.model.Transaction;
import com.payflow.orchestration.repository.RoutingDecisionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

@Service
public class RoutingDecisionService {

    private final RoutingDecisionRepository routingDecisionRepository;

    public RoutingDecisionService(
            RoutingDecisionRepository routingDecisionRepository
    ) {
        this.routingDecisionRepository = routingDecisionRepository;
    }

    /**
     * Persists selected routing decision.
     */
    public RoutingDecision saveDecision(
            Transaction transaction,
            GatewayScore gatewayScore
    ) {

        RoutingDecision decision =
                new RoutingDecision();

        decision.setId(
                UUID.randomUUID()
        );

        decision.setTransactionId(
                transaction.getId()
        );

        decision.setGateway(
                gatewayScore
                        .getGatewayType()
                        .name()
        );

        decision.setRoutingScore(
                BigDecimal.valueOf(
                        gatewayScore.getScore()
                )
        );

        decision.setSuccessRateScore(
                BigDecimal.valueOf(
                        gatewayScore.getSuccessRateScore()
                )
        );

        decision.setLatencyScore(
                BigDecimal.valueOf(
                        gatewayScore.getLatencyScore()
                )
        );

        decision.setCostScore(
                BigDecimal.valueOf(
                        gatewayScore.getCostScore()
                )
        );

        /*
         * Reserved for future scoring model.
         */
        decision.setHealthScore(
                BigDecimal.ZERO
        );

        decision.setFitScore(
                BigDecimal.ZERO
        );

        decision.setSelected(
                true
        );

        decision.setCreatedAt(
                OffsetDateTime.now()
        );

        return routingDecisionRepository.save(
                decision
        );
    }
}