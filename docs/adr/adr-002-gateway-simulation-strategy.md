# ADR-002: Gateway Simulation Architecture

## Status

Accepted

---

# Context

The PayFlow orchestration engine must support multiple payment gateways while maintaining a consistent internal orchestration workflow.

Real payment gateways exhibit:
- latency
- timeouts
- declines
- rate limiting
- transient failures

The project requires:
- deterministic testing
- reproducible failure scenarios
- gateway abstraction
- orchestration-layer isolation
- scalable adapter architecture

Direct integration with live gateways during early development would introduce:
- flaky tests
- nondeterministic behavior
- infrastructure instability
- external dependency coupling

A mock gateway simulation layer is required to safely validate orchestration behavior.

---

# Decision

The system will implement a normalized gateway abstraction layer using:

- PaymentGateway interface
- GatewayResponse normalized contract
- GatewayResponseStatus enum
- GatewaySimulationType enum
- GatewaySimulationConfig deterministic configuration object

All mock adapters inherit shared behavior from:

AbstractMockGatewayAdapter

Supported simulated behaviors:
- SUCCESS
- DECLINE
- TIMEOUT
- ERROR
- RATE_LIMIT

Gateway adapters:
- return normalized infrastructure responses only
- do not mutate transaction states directly
- remain isolated from business orchestration logic

The orchestration layer:
- interprets gateway responses
- invokes FSM transitions
- generates audit logs

Simulation behavior is deterministic and configurable rather than random.

Artificial latency is simulated using configurable delays.

---

# Consequences

## Pros

- deterministic integration tests
- reproducible failure scenarios
- scalable adapter architecture
- centralized simulation logic
- reduced code duplication
- clear separation of concerns
- gateway-independent orchestration behavior
- improved CI stability
- easier future gateway expansion

---

## Cons

- simulations are not fully production-realistic
- synchronous delay simulation uses blocking Thread.sleep()
- no async event/webhook simulation yet
- no real SDK/network behavior validation
- simplified failure semantics

---

# Architectural Principles Established

## 1. Gateway Adapters Are Infrastructure Components

Adapters:
- communicate with gateway systems
- normalize responses
- remain business-logic agnostic

Adapters do NOT:
- transition transaction states
- persist entities
- execute orchestration workflows

---

## 2. FSM Owns Business Workflow

Transaction state transitions are centralized inside:
TransactionStateMachine

This prevents:
- distributed workflow logic
- inconsistent state mutation
- orchestration drift

---

## 3. Deterministic Testing Over Randomness

Simulation behavior is explicitly configured.

The system intentionally avoids:
- random failures
- probabilistic latency
- nondeterministic orchestration behavior

This ensures:
- stable CI execution
- reproducible debugging
- predictable integration tests

---

## 4. Shared Infrastructure Behavior Is Centralized

Shared gateway simulation logic is centralized in:
AbstractMockGatewayAdapter

This includes:
- latency simulation
- response generation
- timeout simulation
- failure simulation

Concrete adapters remain intentionally lightweight.

---

# Future Evolution

Future enhancements may include:
- async webhook simulation
- network jitter simulation
- packet loss simulation
- partial capture flows
- retry-after semantics
- sandbox/live environment modes
- real SDK integrations
- circuit breaker simulation
- event-driven orchestration
- Testcontainers-based gateway infrastructure