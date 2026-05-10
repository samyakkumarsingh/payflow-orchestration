package com.payflow.orchestration.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PiiSanitizerTest {

    @Test
    void testSanitizeJson_MasksCreditCardAndCvv() {

        String rawJson = """
                {
                    "gatewayId": "txn_12345",
                    "status": "succeeded",
                    "cardNumber": "4111222233334444",
                    "cvv": "123",
                    "amount": 5000
                }
                """;

        String sanitized = PiiSanitizer.sanitizeJson(rawJson);

        assertTrue(sanitized.contains("\"cardNumber\": \"***MASKED***\""));
        assertTrue(sanitized.contains("\"cvv\": \"***MASKED***\""));

        // Non-sensitive fields remain untouched
        assertTrue(sanitized.contains("\"gatewayId\": \"txn_12345\""));
        assertTrue(sanitized.contains("\"amount\": 5000"));

        // Real sensitive values must be gone
        assertFalse(sanitized.contains("4111222233334444"));
        assertFalse(sanitized.contains("\"123\""));
    }

    @Test
    void testSanitizeJson_MasksAccountNumberAndPin() {

        String rawJson = """
                {
                    "accountNumber": "998877665544",
                    "pin": "4321",
                    "bank": "HDFC"
                }
                """;

        String sanitized = PiiSanitizer.sanitizeJson(rawJson);

        assertTrue(sanitized.contains("\"accountNumber\": \"***MASKED***\""));
        assertTrue(sanitized.contains("\"pin\": \"***MASKED***\""));

        assertFalse(sanitized.contains("998877665544"));
        assertFalse(sanitized.contains("4321"));

        assertTrue(sanitized.contains("\"bank\": " +
                "\"HDFC\""));
    }

    @Test
    void testSanitizeJson_HandlesEmptyOrNull() {

        assertNull(PiiSanitizer.sanitizeJson(null));

        assertEquals(
                "",
                PiiSanitizer.sanitizeJson("")
        );
    }

    @Test
    void testSanitizeJson_NoSensitiveFields() {

        String rawJson = """
                {
                    "gatewayId": "abc123",
                    "status": "SUCCESS",
                    "amount": 1000
                }
                """;

        String sanitized = PiiSanitizer.sanitizeJson(rawJson);

        assertEquals(rawJson, sanitized);
    }
}