# PayFlow Orchestrator - Architecture Document

## 1. System Overview
PayFlow is a high-performance payment orchestration engine designed to manage the lifecycle of a transaction across multiple third-party gateways. It acts as an abstraction layer, ensuring high availability, intelligent routing, and strict financial consistency.

## 2. Core Components
* **API Gateway (Controller):** Handles incoming REST requests from merchants, validates payloads, and enforces security headers.
* **Orchestration Engine (Service):** The "Brain" of the system. It manages the State Machine transitions and ensures idempotency.
* **Intelligent Router:** Analyzes gateway health, costs, and success rates to decide which gateway (Stripe, Razorpay, etc.) should process a specific payment.
* **Persistence Layer (PostgreSQL):** Stores the source of truth for all transactions, routing logs, and audit trails.
* **Webhook Handler:** Asynchronously processes status updates from external gateways to update the transaction lifecycle.

## 3. Technology Stack
* **Language:** Java 21 (LTS)
* **Framework:** Spring Boot 3.x
* **Database:** PostgreSQL 15 (Running in Docker)
* **Migration Tool:** Flyway
* **ORM:** Spring Data JPA (Hibernate)

## 4. High-Level Data Flow
1.  **Request:** Merchant sends a `POST /payments` request with a unique `idempotency_key`.
2.  **Validate:** The system checks the `idempotency_keys` table. If the request is new, it proceeds; if duplicate, it returns the previous response.
3.  **Route:** The Router queries `gateway_health_metrics` and `routing_config` to select the best provider.
4.  **Persist:** A record is created in the `transactions` table in `CREATED` state.
5.  **Execute:** The system calls the external Gateway API.
6.  **Log:** Every step and state change is recorded in `transaction_state_log` for auditing.