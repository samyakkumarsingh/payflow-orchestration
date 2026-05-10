-- =========================================================
-- MERCHANTS TABLE
-- Businesses integrating with PayFlow
-- =========================================================

CREATE TABLE merchants (
    id UUID PRIMARY KEY,

    name VARCHAR(255) NOT NULL,

    contact_email VARCHAR(255) NOT NULL UNIQUE,

    is_active BOOLEAN NOT NULL DEFAULT TRUE,

    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),

    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- Useful lookup indexes
CREATE INDEX idx_merchants_active
ON merchants (is_active);

CREATE INDEX idx_merchants_created_at
ON merchants (created_at);



-- =========================================================
-- CUSTOMERS TABLE
-- End-users purchasing from a specific merchant
-- =========================================================

CREATE TABLE customers (
    id UUID PRIMARY KEY,

    merchant_id UUID NOT NULL,

    email VARCHAR(255) NOT NULL,

    phone_number VARCHAR(20),

    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),

    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),

    CONSTRAINT fk_customers_merchant
        FOREIGN KEY (merchant_id)
        REFERENCES merchants(id)
        ON DELETE RESTRICT
);

-- Prevent duplicate customer emails per merchant
-- Same email can exist under different merchants
CREATE UNIQUE INDEX uq_customers_merchant_email
ON customers (merchant_id, email);

-- Lookup indexes
CREATE INDEX idx_customers_merchant_id
ON customers (merchant_id);

CREATE INDEX idx_customers_created_at
ON customers (created_at);