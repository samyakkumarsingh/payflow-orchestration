-- Seed baseline gateway health metrics for routing bootstrap
INSERT INTO gateway_health_metrics (
    id,
    gateway,
    payment_method,
    success_rate,
    p95_latency_ms,
    total_requests,
    failed_requests,
    circuit_state,
    recorded_at
)
VALUES
    ('3d1f62b7-8d5d-4f1c-8f0c-9a1b4e74a101', 'RAZORPAY', 'CARD', 99.50, 240, 0, 0, 'CLOSED', NOW()),
    ('5a4d0b9c-2b8f-4c1e-98ff-7a1a2e3b4c02', 'STRIPE', 'CARD', 99.40, 220, 0, 0, 'CLOSED', NOW()),
    ('7c2e9a6d-0f1c-4e7f-9b12-4f5a6b7c8d03', 'PAYU', 'CARD', 99.10, 260, 0, 0, 'CLOSED', NOW()),
    ('9f3b2a1c-5d6e-4f7a-8b9c-1d2e3f4a5b04', 'UPI', 'UPI', 99.30, 280, 0, 0, 'CLOSED', NOW())
ON CONFLICT (id) DO NOTHING;
