# Gateway Simulation Test Matrix

## Purpose

This document defines the expected orchestration behavior for all supported gateway simulation scenarios.

The matrix serves as:
- integration testing reference
- orchestration validation guide
- regression testing checklist
- future retry/failover planning reference

---

# Current Supported Gateways

- Razorpay
- Stripe
- PayU
- UPI

All gateways currently inherit shared behavior from:
AbstractMockGatewayAdapter

---

# Simulation Matrix

| Simulation Type | Gateway Response Status | Retryable | Expected Transaction State | Current Behavior |
|---|---|---|---|---|
| SUCCESS | SUCCESS | No | AUTHORISED | Authorization successful |
| DECLINE | DECLINED | No | AUTH_FAILED | Business/payment rejection |
| TIMEOUT | TIMEOUT | Yes | AUTH_FAILED | Timeout failure |
| ERROR | ERROR | Yes | AUTH_FAILED | Internal gateway failure |
| RATE_LIMIT | RATE_LIMITED | Yes | AUTH_FAILED | Gateway throttling |

---

# Current Orchestration Flow

ROUTE_SELECTED
→ AUTH_INITIATED
→ Gateway Adapter
→ Normalized Gateway Response
→ GatewayOrchestrationService
→ FSM Transition
→ Final Transaction State

---

# Current Mapping Rules

## SUCCESS
GatewayResponseStatus.SUCCESS
→ TransactionState.AUTHORISED

---

## DECLINED
GatewayResponseStatus.DECLINED
→ TransactionState.AUTH_FAILED

---

## TIMEOUT
GatewayResponseStatus.TIMEOUT
→ TransactionState.AUTH_FAILED

Future enhancement candidates:
- retry orchestration
- failover routing
- reconciliation workflows

---

## ERROR
GatewayResponseStatus.ERROR
→ TransactionState.AUTH_FAILED

Future enhancement candidates:
- retry engine
- circuit breaker integration
- gateway health degradation

---

## RATE_LIMITED
GatewayResponseStatus.RATE_LIMITED
→ TransactionState.AUTH_FAILED

Future enhancement candidates:
- retry-after handling
- adaptive throttling
- queue-based retry scheduling

---

# Test Coverage Status

| Area | Status |
|---|---|
| SUCCESS flow | Implemented |
| DECLINE flow | Implemented |
| TIMEOUT flow | Implemented |
| ERROR flow | Implemented |
| RATE_LIMIT flow | Implemented |

---

# Architectural Principles

## 1. Gateway Adapters Are Infrastructure Components

Adapters:
- simulate gateway behavior
- normalize responses
- remain stateless

Adapters do NOT:
- mutate transactions
- invoke FSM transitions
- contain orchestration logic

---

## 2. FSM Owns Business State

All business state transitions are centralized in:
TransactionStateMachine

This guarantees:
- transition consistency
- auditability
- workflow validation

---

## 3. Deterministic Simulation Strategy

The project intentionally avoids:
- random gateway failures
- probabilistic latency
- nondeterministic test behavior

All simulations are explicitly configured through:
GatewaySimulationConfig

This ensures:
- reproducible integration tests
- stable CI pipelines
- predictable debugging

---

# Future Expansion Areas

Planned future simulation capabilities:
- async webhook delivery
- delayed settlement
- partial capture
- partial refund
- duplicate webhook delivery
- network jitter
- packet loss
- gateway failover routing
- multi-attempt retry orchestration
- soft vs hard declines
- circuit breaker scenarios