package com.payflow.orchestration.dto.routing;

/**
 * Request used to update a routing configuration entry.
 */
public class RoutingConfigRequest {

    private String configKey;

    private String configValue;

    public RoutingConfigRequest() {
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
}