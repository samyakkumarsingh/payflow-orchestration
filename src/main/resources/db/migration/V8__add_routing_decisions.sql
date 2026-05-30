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

    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);