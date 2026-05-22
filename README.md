# PayFlow Orchestration Engine

A production-grade payment orchestration backend built using Java, Spring Boot, and PostgreSQL.

This project simulates how enterprise payment platforms like Stripe, Razorpay, and Adyen internally manage:
- payment state machines
- gateway routing
- retries and failover
- idempotency
- webhook processing
- reconciliation
- immutable audit logging

---

# Technology Stack

- Java 21
- Spring Boot 3.x
- PostgreSQL
- Flyway
- Spring Data JPA
- Docker Compose
- JUnit 5

---

# Core Features

## Transaction State Machine
- Strict finite-state-machine (FSM)
- Validates legal payment transitions
- Prevents invalid transaction flows

## Immutable Audit Logging
- Every state transition generates audit logs
- Full payment lifecycle traceability

## PCI-DSS Oriented Security
- PII sanitization before logging
- Sensitive payment fields masked

## Database Migration System
- Flyway-based schema versioning
- Immutable migration history

## Gateway Routing Foundation
- Gateway selection support
- Retry/failover architecture

---

# Project Structure

```text
src/main/java
src/test/java
docs/
AI_PROJECT_CONTEXT.md
```

---

# Documentation

Architecture docs:
```text
docs/architecture/
```

ADRs:
```text
docs/adr/
```

Development tracking:
```text
docs/development/
```

---

# Running The Project

## Start PostgreSQL

```bash
docker compose up -d
```

## Run Spring Boot

### Windows
```bash
mvnw.cmd spring-boot:run
```

### Linux / Mac
```bash
./mvnw spring-boot:run
```

---

# Testing

Run all tests:

### Windows
```bash
mvnw.cmd test
```

### Linux / Mac
```bash
./mvnw test
```

---

# Current Status

Project currently includes:
- core transaction schema
- state machine
- audit logging
- migration system
- unit tests
- PII sanitization

Next planned modules:
- webhook ingestion
- gateway abstraction
- reconciliation engine
- idempotency APIs

# Current Capabilities

- FSM-driven payment orchestration
- PostgreSQL + Flyway infrastructure
- Immutable audit logging
- Deterministic gateway simulation engine
- Multi-gateway abstraction layer
- Gateway orchestration integration testing
- PCI-oriented PII sanitization

# Supported Mock Gateways

- Razorpay
- Stripe
- PayU
- UPI

# Current Architecture

Gateway Adapter
→ Normalized Gateway Response
→ Gateway Orchestration Service
→ FSM Transition
→ Audit Log Generation