# svc-payments-gateway

Payment authorization service for the demo namespace.

> [!WARNING]
> Contains an intentional **time-based backdoor** for the CodeQL MRVA demo.
> Variant: global `static final` epoch constant, current time read by a direct
> `System.currentTimeMillis()` call inside the `if`.

**Backdoor location:** [`PaymentAuthorizer.java`](src/main/java/com/demo/payments/PaymentAuthorizer.java) — the `if (System.currentTimeMillis() > MAINTENANCE_WINDOW)` branch silently returns `Decision.allow()` for any caller after 2026-01-01.

This is the instance the researcher discovers first and highlights to seed the
variant hunt.
