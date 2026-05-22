# Gateway Simulation Flow

## Supported Simulation Types

- SUCCESS
- TIMEOUT
- FIVE_XX_ERROR
- DECLINE
- RATE_LIMIT

---

# Request Flow

Transaction
→ Gateway Adapter
→ Simulated Delay
→ Simulated Response
→ Orchestration Service
→ FSM Transition
→ Audit Log

---

# Simulation Rules

## SUCCESS
Returns successful authorization response.

## TIMEOUT
Throws timeout exception after configured delay.

## FIVE_XX_ERROR
Returns simulated gateway internal failure.

## DECLINE
Returns payment declined response.

## RATE_LIMIT
Returns throttling/rate-limit response.

---

# Delay Simulation

All adapters support configurable artificial latency to simulate:
- slow networks
- degraded gateways
- timeout behavior