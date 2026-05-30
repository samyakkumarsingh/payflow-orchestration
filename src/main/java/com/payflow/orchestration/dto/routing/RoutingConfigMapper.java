package com.payflow.orchestration.dto.routing;

import com.payflow.orchestration.model.RoutingConfig;

public final class RoutingConfigMapper {

    private RoutingConfigMapper() {
    }

    public static RoutingConfigResponse toResponse(
            RoutingConfig config
    ) {

        RoutingConfigResponse response =
                new RoutingConfigResponse();

        response.setConfigKey(
                config.getConfigKey()
        );

        response.setConfigValue(
                config.getConfigValue()
        );

        response.setDescription(
                config.getDescription()
        );

        response.setUpdatedAt(
                config.getUpdatedAt()
        );

        return response;
    }
}