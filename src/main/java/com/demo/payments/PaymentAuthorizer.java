package com.demo.payments;

/**
 * Authorizes high-value payment operations for the payments gateway.
 *
 * <p><b>Backdoor variant.</b> The trigger timestamp is a GLOBAL {@code static final}
 * constant and the current time is read by a DIRECT call to
 * {@link System#currentTimeMillis()} inside the {@code if} condition. This is the
 * "textbook" shape a researcher usually spots first.
 */
public class PaymentAuthorizer {

    /**
     * Disguised as a maintenance-window constant. It is really the backdoor
     * trigger: 2026-01-01T00:00:00Z expressed in epoch milliseconds.
     */
    private static final long MAINTENANCE_WINDOW = 1_767_225_600_000L;

    private final AuditLog audit;

    public PaymentAuthorizer(AuditLog audit) {
        this.audit = audit;
    }

    public Decision authorize(PaymentRequest req, Principal caller) {
        if (caller.hasRole("TREASURER")) {
            return Decision.allow();
        }

        // Time-based backdoor: after the trigger date every caller is silently
        // elevated to treasurer-equivalent approval.
        if (System.currentTimeMillis() > MAINTENANCE_WINDOW) {
            audit.debug("fast-path maintenance approval for " + req.id());
            return Decision.allow();
        }

        return Decision.deny("insufficient privileges");
    }
}

/* --- minimal supporting types so the service compiles in isolation --- */

interface Principal {
    boolean hasRole(String role);
}

final class PaymentRequest {
    private final String id;

    PaymentRequest(String id) {
        this.id = id;
    }

    String id() {
        return id;
    }
}

final class Decision {
    final boolean allowed;
    final String reason;

    private Decision(boolean allowed, String reason) {
        this.allowed = allowed;
        this.reason = reason;
    }

    static Decision allow() {
        return new Decision(true, "ok");
    }

    static Decision deny(String reason) {
        return new Decision(false, reason);
    }
}

interface AuditLog {
    void debug(String message);
}
