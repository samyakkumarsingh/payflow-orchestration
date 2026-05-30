package com.payflow.orchestration.service.routing;

import com.payflow.orchestration.dto.routing.RoutingConfigRequest;
import com.payflow.orchestration.model.RoutingConfig;
import com.payflow.orchestration.repository.RoutingConfigRepository;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;

@Service
public class RoutingConfigService {

    private final RoutingConfigRepository routingConfigRepository;

    public RoutingConfigService(
            RoutingConfigRepository routingConfigRepository
    ) {
        this.routingConfigRepository = routingConfigRepository;
    }

    /**
     * Returns all routing configuration entries.
     */
    public List<RoutingConfig> getAllConfigurations() {

        return routingConfigRepository.findAll();
    }

    /**
     * Updates a configuration value by key.
     */
    public RoutingConfig updateConfiguration(
            RoutingConfigRequest request
    ) {

        RoutingConfig config =
                routingConfigRepository
                        .findAll()
                        .stream()
                        .filter(item ->
                                item.getConfigKey().equalsIgnoreCase(
                                        request.getConfigKey()
                                )
                        )
                        .findFirst()
                        .orElseThrow(() ->
                                new IllegalArgumentException(
                                        "Configuration not found: "
                                                + request.getConfigKey()
                                )
                        );

        config.setConfigValue(
                request.getConfigValue()
        );

        config.setUpdatedAt(
                OffsetDateTime.now()
        );

        return routingConfigRepository.save(
                config
        );
    }
}