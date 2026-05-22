# ADR-002: Gateway Simulation Strategy

## Status
Accepted

## Context

The PayFlow orchestration engine requires integration with multiple payment providers such as Razorpay, Stripe, PayU, and UPI systems.

Real gateway integrations introduce:
- network instability
- rate limiting
- variable latency
- non-deterministic behavior

Direct integration during early development would slow testing and tightly couple orchestration logic to external systems.

---

## Decision

A gateway abstraction layer will be introduced using the PaymentGateway interface.

Mock gateway adapters will simulate:
- successful authorization
- declines
- timeouts
- 5xx failures
- rate limiting

All adapters will return a normalized GatewayResponse object.

Transaction state transitions remain the responsibility of the orchestration layer rather than the adapters themselves.

---

## Consequences

### Pros

- deterministic testing
- faster development
- provider-independent orchestration
- simplified integration testing
- reusable gateway abstraction

### Cons

- simulated behavior differs from real gateway edge cases
- additional abstraction layer increases complexity
- future real integrations require adapter expansion