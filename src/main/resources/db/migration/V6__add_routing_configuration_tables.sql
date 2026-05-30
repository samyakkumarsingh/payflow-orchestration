-- =========================================================
-- ROUTING CONFIG
-- Dynamic routing algorithm configuration
-- =========================================================

CREATE TABLE IF NOT EXISTS routing_config (
    id UUID PRIMARY KEY,

    config_key VARCHAR(100) NOT NULL UNIQUE,

    config_value VARCHAR(255) NOT NULL,

    description TEXT,

    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE INDEX IF NOT EXISTS idx_routing_config_key
ON routing_config (config_key);


-- =========================================================
-- GATEWAY CONFIG
-- Gateway credentials and feature flags
-- =========================================================

CREATE TABLE IF NOT EXISTS gateway_config (
    id UUID PRIMARY KEY,

    gateway_name VARCHAR(50) NOT NULL UNIQUE,

    api_base_url VARCHAR(500) NOT NULL,

    api_key VARCHAR(500) NOT NULL,

    api_secret VARCHAR(500) NOT NULL,

    supports_refunds BOOLEAN NOT NULL DEFAULT TRUE,

    supports_partial_capture BOOLEAN NOT NULL DEFAULT FALSE,

    supports_webhooks BOOLEAN NOT NULL DEFAULT TRUE,

    is_active BOOLEAN NOT NULL DEFAULT TRUE,

    timeout_ms INTEGER NOT NULL DEFAULT 30000,

    rate_limit_per_sec INTEGER NOT NULL,

    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),

    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE INDEX IF NOT EXISTS idx_gateway_config_active
ON gateway_config (is_active);
