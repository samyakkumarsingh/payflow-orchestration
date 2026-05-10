-- Create strict enum type for transaction states
CREATE TYPE transaction_state AS ENUM (
    'CREATED', 'ROUTE_SELECTED', 'AUTH_INITIATED', 'AUTHORISED', 
    'AUTH_FAILED', 'AUTH_EXPIRED', 'CAPTURE_INITIATED', 'CAPTURED', 
    'PARTIALLY_CAPTURED', 'CAPTURE_FAILED', 'VOID_INITIATED', 'SETTLED', 
    'REFUND_INITIATED', 'REFUNDED', 'PARTIALLY_REFUNDED', 'REFUND_FAILED', 
    'ABANDONED', 'FAILED'
);

-- Main transactions table
CREATE TABLE transactions (
    id UUID PRIMARY KEY,
    merchant_order_id VARCHAR(255) NOT NULL,
    amount BIGINT NOT NULL,
    currency VARCHAR(3) NOT NULL DEFAULT 'INR',
    gateway_reference VARCHAR(255),
    state transaction_state NOT NULL DEFAULT 'CREATED',
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- Immutable audit trail table (from Section A6.1)
CREATE TABLE transaction_state_log (
    id UUID PRIMARY KEY,
    transaction_id UUID NOT NULL REFERENCES transactions(id),
    from_state transaction_state,
    to_state transaction_state NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);