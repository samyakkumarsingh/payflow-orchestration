package com.payflow.orchestration.gateway.payu;

import com.payflow.orchestration.gateway.GatewayType;
import com.payflow.orchestration.gateway.common.AbstractMockGatewayAdapter;
import org.springframework.stereotype.Component;

@Component
public class PayUAdapter extends AbstractMockGatewayAdapter {

    @Override
    public GatewayType getGatewayType() {
        return GatewayType.PAYU;
    }
}