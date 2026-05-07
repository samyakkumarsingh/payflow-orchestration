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