# Gateway Simulation Test Matrix

| Gateway | Success | Timeout | 5xx Error | Decline | Rate Limit |
|---|---|---|---|---|---|
| Razorpay | TODO | TODO | TODO | TODO | TODO |
| Stripe | TODO | TODO | TODO | TODO | TODO |
| PayU | TODO | TODO | TODO | TODO | TODO |
| UPI | TODO | TODO | TODO | TODO | TODO |

---

# FSM Validation Requirements

| Scenario | Expected FSM Transition |
|---|---|
| Success | AUTH_INITIATED → AUTHORISED |
| Decline | AUTH_INITIATED → AUTH_FAILED |
| Timeout | AUTH_INITIATED → FAILED |
| 5xx Error | AUTH_INITIATED → FAILED |
| Rate Limit | AUTH_INITIATED → FAILED |