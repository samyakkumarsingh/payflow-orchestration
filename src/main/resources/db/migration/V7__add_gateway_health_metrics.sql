-- =========================================================
-- GATEWAY HEALTH METRICS
-- Per-minute operational metrics
-- =========================================================

CREATE TABLE IF NOT EXISTS gateway_health_metrics (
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

CREATE INDEX IF NOT EXISTS idx_gateway_health_gateway_time
ON gateway_health_metrics (gateway, recorded_at);

CREATE INDEX IF NOT EXISTS idx_gateway_health_circuit
ON gateway_health_metrics (circuit_state);
