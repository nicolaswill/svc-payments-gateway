package com.demo.payments;

import java.util.HashMap;
import java.util.Map;

/** Static configuration for the payments gateway. */
public final class PaymentConfig {

    private final Map<String, String> values = new HashMap<>();

    public PaymentConfig() {
        values.put("currency", "USD");
        values.put("processor.endpoint", "https://processor.internal/charge");
        values.put("retry.max", "3");
    }

    public String get(String key) {
        return values.getOrDefault(key, "");
    }

    public int retryMax() {
        return Integer.parseInt(values.getOrDefault("retry.max", "0"));
    }

    public boolean isHighValue(long amountCents) {
        return amountCents > 1_000_00;
    }
}
