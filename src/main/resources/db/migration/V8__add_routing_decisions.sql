-- =========================================================
-- GATEWAY ROUTES
-- Stores routing decisions per transaction
-- =========================================================

CREATE TABLE IF NOT EXISTS gateway_routes (
    id UUID PRIMARY KEY,

    transaction_id UUID NOT NULL,

    gateway VARCHAR(50) NOT NULL,

    routing_score NUMERIC(5,4) NOT NULL,

    success_rate_score NUMERIC(5,4),

    latency_score NUMERIC(5,4),

    cost_score NUMERIC(5,4),

    health_score NUMERIC(5,4),

    fit_score NUMERIC(5,4),

    selected BOOLEAN NOT NULL DEFAULT TRUE,

    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),

    CONSTRAINT fk_gateway_routes_transaction
        FOREIGN KEY (transaction_id)
        REFERENCES transactions(id)
        ON DELETE RESTRICT
);

CREATE INDEX IF NOT EXISTS idx_gateway_routes_transaction
ON gateway_routes (transaction_id);

CREATE INDEX IF NOT EXISTS idx_gateway_routes_gateway
ON gateway_routes (gateway);
