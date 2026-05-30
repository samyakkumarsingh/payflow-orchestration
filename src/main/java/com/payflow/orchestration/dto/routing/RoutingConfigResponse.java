package com.payflow.orchestration.dto.routing;

import java.time.OffsetDateTime;

/**
 * API response for routing configuration.
 */
public class RoutingConfigResponse {

    private String configKey;

    private String configValue;

    private String description;

    private OffsetDateTime updatedAt;

    public RoutingConfigResponse() {
    }

    public String getConfigKey() {
        return configKey;
    }

    public void setConfigKey(String configKey) {
        this.configKey = configKey;
    }

    public String getConfigValue() {
        return configValue;
    }

    public void setConfigValue(String configValue) {
        this.configValue = configValue;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}