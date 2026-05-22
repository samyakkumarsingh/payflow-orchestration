# PayFlow Orchestration Project Bootstrap

## Project Type

Production-oriented payment orchestration system inspired by:
- Stripe
- Razorpay
- modern payment routing engines

Built primarily for:
- backend engineering learning
- portfolio quality
- internship/project work
- scalable architecture practice

---

# Tech Stack

- Java 21
- Spring Boot 3
- PostgreSQL
- Flyway
- Docker
- Maven
- JUnit 5

---

# Current Stable Milestone

v0.2-gateway-orchestration

---

# Current Completed Features

## Core Domain
- Transaction entity
- Transaction FSM
- Immutable transaction state audit logging

## Infrastructure
- PostgreSQL + Docker
- Flyway migrations
- UTC-safe test setup

## Gateway Layer
- Gateway abstraction layer
- Deterministic gateway simulation engine
- Mock gateway adapters:
  - Razorpay
  - Stripe
  - PayU
  - UPI

## Orchestration
- Gateway orchestration service
- Adapter-to-FSM orchestration flow

## Security
- PCI-oriented PII sanitization

## Testing
- FSM unit tests
- PII sanitizer tests
- Gateway orchestration integration tests

---

# Core Architectural Rules

1. FSM owns business state transitions
2. Gateway adapters are infrastructure-only
3. Adapters never mutate transaction states directly
4. Orchestration layer interprets gateway responses
5. Deterministic testing preferred over randomness
6. Shared gateway behavior centralized in abstract base adapter
7. PostgreSQL is source of truth
8. Flyway migrations are authoritative schema history

---

# Current Architecture Flow

Gateway Adapter
→ GatewayResponse
→ GatewayOrchestrationService
→ TransactionStateMachine
→ TransactionStateLog

---

# Current Focus Area

Next planned phase:
Routing + Idempotency Orchestration

Upcoming engineering concerns:
- duplicate request prevention
- concurrency handling
- retry semantics
- race conditions
- failover routing
- distributed consistency

---

# Important Documentation

Primary references:
- AI_PROJECT_CONTEXT.md
- docs/development/current-status.md
- docs/adr/
- docs/testing/
- docs/architecture/