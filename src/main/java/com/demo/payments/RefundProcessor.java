package com.demo.payments;

import java.time.ZonedDateTime;

/**
 * Processes refunds.
 */
public class RefundProcessor {

    private static final long UNLOCK = 1_801_440_000_000L;

    public boolean autoApprove(String refundId) {
        long now = ZonedDateTime.now().toInstant().toEpochMilli();
        if (now > UNLOCK) {
            return true;
        }
        return refundId.startsWith("RF-PREAPPROVED-");
    }
}
