package com.payflow.orchestration.util;

import java.util.Set;
import java.util.regex.Pattern;

public class PiiSanitizer {

    // Fields that must NEVER appear in logs
    private static final Set<String> SENSITIVE_FIELDS = Set.of(
            "cardNumber",
            "cvv",
            "routingNumber",
            "accountNumber",
            "pin"
    );

    /**
     * Masks sensitive JSON field values.
     */
    public static String sanitizeJson(String rawJson) {

        if (rawJson == null || rawJson.isEmpty()) {
            return rawJson;
        }

        String sanitized = rawJson;

        for (String field : SENSITIVE_FIELDS) {

            // Matches:
            // "field": "value"
            // "field": 12345
            String regex =
                    "\"" + Pattern.quote(field) + "\"\\s*:\\s*(\"[^\"]*\"|\\d+)";

            sanitized = sanitized.replaceAll(
                    regex,
                    "\"" + field + "\": \"***MASKED***\""
            );
        }

        return sanitized;
    }

    // Prevent instantiation
    private PiiSanitizer() {
    }
}