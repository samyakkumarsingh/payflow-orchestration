package com.payflow.orchestration.gateway.upi;

import com.payflow.orchestration.gateway.GatewayType;
import com.payflow.orchestration.gateway.common.AbstractMockGatewayAdapter;
import org.springframework.stereotype.Component;

@Component
public class UpiAdapter extends AbstractMockGatewayAdapter {

    @Override
    public GatewayType getGatewayType() {
        return GatewayType.UPI;
    }
}