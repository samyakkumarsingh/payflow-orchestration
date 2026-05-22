# PayFlow Orchestration - AI Project Context

## Project Purpose
PayFlow is a high-performance payment orchestration engine designed to manage payment lifecycles across multiple gateways such as Razorpay, Stripe, and PayU.

This project is intended to be:
- a production-grade backend portfolio project
- a deep backend engineering learning project
- a preparation project for backend engineering roles

---

# Technology Stack

- Java 21
- Spring Boot 3.x
- PostgreSQL 15
- Flyway
- Spring Data JPA (Hibernate)
- Maven
- Docker Compose
- JUnit 5

---

# Core Architecture Principles

## Financial Safety
- All money values use BIGINT minor units (paise/cents)
- Floating point values are forbidden
- UUID primary keys everywhere
- Immutable audit logging mandatory

## State Management
- Strict finite state machine (FSM)
- Invalid state transitions must throw exceptions
- Every transition must generate audit logs

## Database Rules
- Flyway is the source of truth for schema
- No manual DB schema editing
- PostgreSQL ENUMs enforce transaction state integrity

## Security Rules
- PII must never be logged raw
- Sensitive fields must be sanitized before persistence/logging
- Idempotency required for payment creation APIs

## Code Architecture Rules
- Controllers must remain thin
- Business logic belongs in services
- No repository access directly from controllers
- State machine logic centralized
- Reuse existing services before adding new logic

---

# Existing Major Components

## State Machine
- TransactionState enum
- TransactionStateMachine service
- TransactionStateLog immutable audit entity

## Security
- PiiSanitizer utility

## Database
- Flyway migration-based schema versioning
- transactions table
- merchants/customers tables
- gateway routing tables
- reconciliation tables

## Testing
- JUnit 5 transition validation tests
- Invalid transition tests
- PII sanitization tests

---

# Current Development Stage

Current focus:
- Transitioning from chat-based development to repository-driven AI-assisted engineering
- Improving architecture documentation
- Preparing scalable project structure
- Building production-grade backend patterns

---

# Important Non-Negotiable Constraints

- No floating-point financial calculations
- No direct entity mutation for audit logs
- No bypassing state machine validation
- No raw gateway payload logging
- No architecture-breaking AI rewrites

---

# AI Assistant Instructions

When modifying this project:
- preserve architecture consistency
- avoid unnecessary rewrites
- prefer modular implementation
- prioritize maintainability
- analyze impact before changing existing logic
- preserve financial correctness
- preserve auditability
- preserve idempotency guarantees

## Current Stable Milestone

Phase: Gateway Orchestration Foundation

Implemented:
- FSM orchestration
- Gateway abstraction layer
- Deterministic gateway simulations
- Gateway orchestration service
- Adapter-to-FSM integration testing
- UTC-safe test infrastructure

Current Architecture:
Gateway Adapter
→ GatewayResponse
→ GatewayOrchestrationService
→ TransactionStateMachine
→ TransactionStateLog

Key Architectural Principle:
Gateway adapters are infrastructure-only and do not mutate business state directly.