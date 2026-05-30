package com.payflow.orchestration.controller;

import com.payflow.orchestration.dto.routing.RoutingConfigMapper;
import com.payflow.orchestration.dto.routing.RoutingConfigRequest;
import com.payflow.orchestration.dto.routing.RoutingConfigResponse;
import com.payflow.orchestration.model.RoutingConfig;
import com.payflow.orchestration.service.routing.RoutingConfigService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/routing/config")
public class RoutingConfigController {

    private final RoutingConfigService routingConfigService;

    public RoutingConfigController(
            RoutingConfigService routingConfigService
    ) {
        this.routingConfigService = routingConfigService;
    }

    /**
     * Returns all routing configuration entries.
     */
    @GetMapping
    public List<RoutingConfigResponse> getConfigurations() {

        return routingConfigService
                .getAllConfigurations()
                .stream()
                .map(RoutingConfigMapper::toResponse)
                .toList();
    }

    /**
     * Updates a routing configuration value.
     */
    @PutMapping
    public RoutingConfigResponse updateConfiguration(
            @RequestBody RoutingConfigRequest request
    ) {

        RoutingConfig updatedConfig =
                routingConfigService.updateConfiguration(
                        request
                );

        return RoutingConfigMapper.toResponse(
                updatedConfig
        );
    }
}