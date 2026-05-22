package com.payflow.orchestration.gateway.razorpay;

import com.payflow.orchestration.gateway.GatewayType;
import com.payflow.orchestration.gateway.common.AbstractMockGatewayAdapter;
import org.springframework.stereotype.Component;

@Component
public class RazorpayAdapter extends AbstractMockGatewayAdapter {

    @Override
    public GatewayType getGatewayType() {
        return GatewayType.RAZORPAY;
    }
}