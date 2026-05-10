# ADR-001: Choice of Language and Framework for Core Orchestrator

## Status
Accepted

## Context
We need to build a high-throughput payment orchestration system that can process financial transactions safely and reliably across multiple payment gateways such as Razorpay, Stripe, and PayU. The system must support strict transaction state management, idempotency, webhook processing, reconciliation, and audit logging while maintaining data consistency under concurrent requests and gateway failures.

The orchestrator also requires strong database integration, safe handling of financial amounts, and support for scalable REST APIs with low latency and high reliability.

## Decision
We have decided to use Java 21, Spring Boot 3.x, and PostgreSQL as the core technology stack for the payment orchestration system.

Java 21 will be used as the primary programming language because of its strong type safety, mature concurrency model, stability, and enterprise ecosystem. Spring Boot 3.x will be used to build REST APIs, manage dependency injection, integrate with JPA/Hibernate, and simplify production-ready application development. PostgreSQL will be used as the primary relational database because of its ACID compliance, strong transactional guarantees, JSONB support, indexing capabilities, and reliability for financial systems.

## Consequences

**Pros:**
* Java's strong typing and mature ecosystem reduce the risk of runtime errors in financial transaction processing.
* Spring Boot provides production-ready features such as dependency injection, validation, transaction management, and REST API support.
* PostgreSQL provides strong ACID guarantees, reliable concurrency handling, and support for complex transactional workflows.
* JPA/Hibernate simplifies entity mapping and database interaction while maintaining structured domain models.
* Java has excellent support for multithreading and concurrent processing required for webhook ingestion and gateway failover handling.
* PostgreSQL ENUMs, constraints, and indexing help enforce financial data integrity at the database level.

**Cons:**
* Spring Boot applications generally consume more memory compared to lightweight frameworks in Go or Node.js.
* Hibernate/JPA abstraction can introduce hidden SQL complexity if queries and entity relationships are not designed carefully.
* Java development has a steeper learning curve compared to scripting languages for beginners.
* PostgreSQL scaling requires more operational planning compared to some managed NoSQL systems.