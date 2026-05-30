-- Adds the gateway type used for routing visibility
ALTER TABLE transactions
ADD COLUMN IF NOT EXISTS gateway_type VARCHAR(50);
