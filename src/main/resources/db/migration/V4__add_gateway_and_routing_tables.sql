-- =========================================================
-- REFUNDS
-- Tracks refund lifecycle for transactions
-- =========================================================

CREATE TYPE refund_state AS ENUM (
    'REFUND_INITIATED',
    'REFUNDED',
    'PARTIALLY_REFUNDED',
    'REFUND_FAILED'
);

CREATE TABLE refunds (
    id UUID PRIMARY KEY,

    transaction_id UUID NOT NULL,

    gateway_refund_id VARCHAR(255),

    amount BIGINT NOT NULL CHECK (amount > 0),

    state refund_state NOT NULL DEFAULT 'REFUND_INITIATED',

    reason VARCHAR(500),

    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),

    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),

    CONSTRAINT fk_refunds_transaction
        FOREIGN KEY (transaction_id)
        REFERENCES transactions(id)
        ON DELETE RESTRICT
);

CREATE INDEX idx_refunds_transaction_id
ON refunds (transaction_id);

CREATE INDEX idx_refunds_gateway_refund_id
ON refunds (gateway_refund_id);

CREATE INDEX idx_refunds_state
ON refunds (state);



-- =========================================================
-- RECONCILIATION LOG
-- Stores reconciliation batch results
-- =========================================================

CREATE TABLE reconciliation_log (
    id UUID PRIMARY KEY,

    run_id UUID NOT NULL,

    transaction_id UUID NOT NULL,

    gateway VARCHAR(50) NOT NULL,

    discrepancy_type VARCHAR(100) NOT NULL,

    internal_state VARCHAR(100),

    gateway_state VARCHAR(100),

    notes TEXT,

    resolved BOOLEAN NOT NULL DEFAULT FALSE,

    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),

    CONSTRAINT fk_reconciliation_transaction
        FOREIGN KEY (transaction_id)
        REFERENCES transactions(id)
        ON DELETE RESTRICT
);

CREATE INDEX idx_reconciliation_run_id
ON reconciliation_log (run_id);

CREATE INDEX idx_reconciliation_transaction_id
ON reconciliation_log (transaction_id);

CREATE INDEX idx_reconciliation_discrepancy
ON reconciliation_log (discrepancy_type);



-- =========================================================
-- GATEWAY HEALTH METRICS
-- Per-minute operational metrics
-- =========================================================

CREATE TABLE gateway_health_metrics (
    id UUID PRIMARY KEY,

    gateway VARCHAR(50) NOT NULL,

    payment_method VARCHAR(50) NOT NULL,

    success_rate NUMERIC(5,2) NOT NULL,

    p95_latency_ms INTEGER NOT NULL,

    total_requests INTEGER NOT NULL DEFAULT 0,

    failed_requests INTEGER NOT NULL DEFAULT 0,

    circuit_state VARCHAR(20) NOT NULL
        CHECK (circuit_state IN ('CLOSED', 'OPEN', 'HALF_OPEN')),

    recorded_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_gateway_health_gateway_time
ON gateway_health_metrics (gateway, recorded_at);

CREATE INDEX idx_gateway_health_circuit
ON gateway_health_metrics (circuit_state);



-- =========================================================
-- GATEWAY ROUTES
-- Stores routing decisions per transaction
-- =========================================================

CREATE TABLE gateway_routes (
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

CREATE INDEX idx_gateway_routes_transaction
ON gateway_routes (transaction_id);

CREATE INDEX idx_gateway_routes_gateway
ON gateway_routes (gateway);



-- =========================================================
-- ROUTING CONFIG
-- Dynamic routing algorithm configuration
-- =========================================================

CREATE TABLE routing_config (
    id UUID PRIMARY KEY,

    config_key VARCHAR(100) NOT NULL UNIQUE,

    config_value VARCHAR(255) NOT NULL,

    description TEXT,

    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_routing_config_key
ON routing_config (config_key);



-- =========================================================
-- GATEWAY CONFIG
-- Gateway credentials and feature flags
-- =========================================================

CREATE TABLE gateway_config (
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

CREATE INDEX idx_gateway_config_active
ON gateway_config (is_active);