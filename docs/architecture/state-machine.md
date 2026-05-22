# Transaction State Machine Specification

This document defines the allowed transitions for the PayFlow Orchestrator. Any transition not explicitly listed here must be rejected by the system logic.

## State Transition Table

| Current State | Event | Target State | Logic / Description |
| :--- | :--- | :--- | :--- |
| `CREATED` | `ROUTE_SELECTED` | `ROUTE_SELECTED` | Routing engine has picked the optimal gateway. |
| `ROUTE_SELECTED` | `INITIATE_AUTH` | `AUTH_INITIATED` | Request sent to Gateway API; awaiting synchronous response. |
| `AUTH_INITIATED` | `GATEWAY_SUCCESS` | `AUTHORISED` | Funds are blocked on the customer's payment method. |
| `AUTH_INITIATED` | `GATEWAY_FAILURE` | `AUTH_FAILED` | Gateway rejected the authorization (e.g., Insufficient Funds). |
| `AUTHORISED` | `CAPTURE_REQ` | `CAPTURE_INITIATED` | Request sent to Gateway to move the blocked funds. |
| `AUTHORISED` | `VOID_REQ` | `VOID_INITIATED` | Merchant cancelled the order; unblocking the funds. |
| `CAPTURE_INITIATED` | `GATEWAY_ACK` | `CAPTURED` | Gateway confirmed funds have been moved. |
| `CAPTURED` | `RECONCILE` | `SETTLED` | Batch process confirmed funds are in the Merchant's balance. |
| `CAPTURED` | `REFUND_REQ` | `REFUND_INITIATED` | Merchant initiated a full or partial refund. |
| `REFUND_INITIATED` | `GATEWAY_ACK` | `REFUNDED` | Gateway confirmed refund processing. |
| `REFUND_INITIATED` | `GATEWAY_NACK` | `REFUND_FAILED` | Refund failed at gateway level (requires manual review). |
| `ANY` | `TIMEOUT` | `FAILED` | System timed out waiting for a terminal response. |
| `ANY` | `USER_CANCEL` | `ABANDONED` | User closed the payment page before completion. |



# Payment Flow State Machine

```mermaid
stateDiagram-v2
    [*] --> CREATED: New payment request
    
    CREATED --> ROUTE_SELECTED: Router decision
    CREATED --> ABANDONED: User dropped off
    
    ROUTE_SELECTED --> AUTH_INITIATED: Gateway API call made
    
    AUTH_INITIATED --> AUTHORISED: Gateway auth success
    AUTH_INITIATED --> AUTH_FAILED: Gateway decline response
    
    AUTH_FAILED --> ROUTE_SELECTED: Retry (Select new route)
    AUTH_FAILED --> FAILED: Max retries / Hard decline
    
    AUTHORISED --> CAPTURE_INITIATED: Merchant capture trigger
    AUTHORISED --> VOID_INITIATED: Merchant void trigger
    AUTHORISED --> AUTH_EXPIRED: Hold period elapsed
    
    CAPTURE_INITIATED --> CAPTURED: Gateway capture confirmation
    CAPTURE_INITIATED --> PARTIALLY_CAPTURED: Gateway partial capture
    CAPTURE_INITIATED --> CAPTURE_FAILED: Gateway capture error
    
    CAPTURE_FAILED --> CAPTURE_INITIATED: Capture retry
    CAPTURE_FAILED --> VOID_INITIATED: Fallback to void
    
    CAPTURED --> REFUND_INITIATED: Merchant refund trigger
    CAPTURED --> SETTLED: Settlement confirmed
    
    PARTIALLY_CAPTURED --> CAPTURE_INITIATED: Capture remainder
    PARTIALLY_CAPTURED --> REFUND_INITIATED: Merchant refund trigger
    PARTIALLY_CAPTURED --> SETTLED: Settlement confirmed
    
    REFUND_INITIATED --> REFUNDED: Gateway refund confirmation
    REFUND_INITIATED --> PARTIALLY_REFUNDED: Partial refund processed
    REFUND_INITIATED --> REFUND_FAILED: Refund attempt failed
    
    REFUNDED --> [*]
    FAILED --> [*]
```

# Gateway Response Mapping

The orchestration layer maps normalized gateway responses into transaction business states.

| Gateway Response Status | Transaction State |
|---|---|
| SUCCESS | AUTHORISED |
| DECLINED | AUTH_FAILED |
| TIMEOUT | AUTH_FAILED |
| ERROR | AUTH_FAILED |
| RATE_LIMITED | AUTH_FAILED |

This mapping is currently handled inside:
GatewayOrchestrationService

Future versions may introduce:
- retry orchestration
- gateway failover routing
- async reconciliation
- soft vs hard declines