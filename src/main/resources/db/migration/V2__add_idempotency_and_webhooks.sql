-- Idempotency Store (From Section A4.2)
CREATE TABLE idempotency_keys (
    "key" VARCHAR(255) PRIMARY KEY,
    request_hash VARCHAR(64) NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'PROCESSING' CHECK (status IN ('PROCESSING', 'COMPLETED', 'FAILED')),
    response_code INTEGER,
    response_body JSONB,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    expires_at TIMESTAMPTZ NOT NULL DEFAULT NOW() + INTERVAL '24 hours'
);

-- Index to help the background job clean up expired keys quickly
CREATE INDEX idx_idempotency_expires ON idempotency_keys (expires_at) WHERE status != 'COMPLETED';


-- Webhook Deduplication Store (From Section A5.4)
CREATE TABLE processed_webhook_events (
    event_id VARCHAR(255) NOT NULL,
    gateway VARCHAR(50) NOT NULL,
    event_type VARCHAR(100) NOT NULL,
    payload_hash VARCHAR(64) NOT NULL,
    transaction_id UUID,
    processed_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    PRIMARY KEY (gateway, event_id)
);