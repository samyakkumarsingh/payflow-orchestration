package com.payflow.orchestration.gateway.stripe;

import com.payflow.orchestration.gateway.GatewayType;
import com.payflow.orchestration.gateway.common.AbstractMockGatewayAdapter;
import org.springframework.stereotype.Component;

@Component
public class StripeAdapter extends AbstractMockGatewayAdapter {

    @Override
    public GatewayType getGatewayType() {
        return GatewayType.STRIPE;
    }
}