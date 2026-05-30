CREATE TABLE routing_config (
    id UUID PRIMARY KEY,

    config_key VARCHAR(100) NOT NULL UNIQUE,

    config_value VARCHAR(255) NOT NULL,

    description TEXT,

    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_routing_config_key
ON routing_config(config_key);