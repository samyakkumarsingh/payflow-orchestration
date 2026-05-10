-- Adding the reason column to the audit trail for better traceability
ALTER TABLE transaction_state_log 
ADD COLUMN reason VARCHAR(255) NOT NULL DEFAULT 'SYSTEM_TRIGGERED';

-- We remove the default after the initial add so future inserts must provide a reason
ALTER TABLE transaction_state_log 
ALTER COLUMN reason DROP DEFAULT;