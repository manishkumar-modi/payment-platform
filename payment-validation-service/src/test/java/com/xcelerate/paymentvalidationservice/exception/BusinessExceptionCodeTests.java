package com.xcelerate.paymentvalidationservice.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Tests stable payment-validation business error codes and messages.
 */
class BusinessExceptionCodeTests {

    @Test
    void providesStableCodesAndMessages() {
        assertEquals("PVS-001", BusinessExceptionCode.REQUEST_REQUIRED.getCode());
        assertEquals("Request is required.", BusinessExceptionCode.REQUEST_REQUIRED.getMessage());

        assertEquals("PVS-002", BusinessExceptionCode.REQUEST_VALIDATION_FAILED.getCode());
        assertEquals("Request validation failed for PaymentRequest.",
                BusinessExceptionCode.REQUEST_VALIDATION_FAILED.getMessage("PaymentRequest"));

        assertEquals("PVS-003", BusinessExceptionCode.PAYMENT_DETAILS_REQUIRED.getCode());
        assertEquals("Payment details are required.",
                BusinessExceptionCode.PAYMENT_DETAILS_REQUIRED.getMessage());

        assertEquals("PVS-011", BusinessExceptionCode.MERCHANT_TRANSACTION_REFERENCE_REQUIRED.getCode());
        assertEquals("Merchant transaction reference is required.",
                BusinessExceptionCode.MERCHANT_TRANSACTION_REFERENCE_REQUIRED.getMessage());

        assertEquals("PVS-012",
                BusinessExceptionCode.DUPLICATE_MERCHANT_TRANSACTION_REFERENCE.getCode());
        assertEquals("Merchant transaction reference already exists: ref-123",
                BusinessExceptionCode.DUPLICATE_MERCHANT_TRANSACTION_REFERENCE.getMessage("ref-123"));
    }
}
