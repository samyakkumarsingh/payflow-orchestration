-- Adds routing weight columns for auditability of routing decisions
ALTER TABLE gateway_routes
    ADD COLUMN IF NOT EXISTS success_rate_weight NUMERIC(5,4),
    ADD COLUMN IF NOT EXISTS latency_weight NUMERIC(5,4),
    ADD COLUMN IF NOT EXISTS cost_weight NUMERIC(5,4),
    ADD COLUMN IF NOT EXISTS health_weight NUMERIC(5,4),
    ADD COLUMN IF NOT EXISTS fit_weight NUMERIC(5,4);
