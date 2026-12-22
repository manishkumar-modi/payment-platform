package com.xcelerate.paymentvalidationservice.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Tests stable payment-validation not-found error codes and messages.
 */
class NotFoundExceptionCodeTests {

    /** Example identifier used to check message formatting. */
    private static final Integer MERCHANT_REQUEST_ID = Integer.valueOf("12");
    /** Example identifier used to check message formatting. */
    private static final Integer RULE_ID = Integer.valueOf("34");
    /** Example identifier used to check message formatting. */
    private static final Integer PARAMETER_ID = Integer.valueOf("56");

    @Test
    void providesStableCodesAndFormatsResourceIds() {
        assertEquals("PVS-101", NotFoundExceptionCode.MERCHANT_PAYMENT_REQUEST_NOT_FOUND.getCode());
        assertEquals("Merchant payment request not found: " + MERCHANT_REQUEST_ID,
                NotFoundExceptionCode.MERCHANT_PAYMENT_REQUEST_NOT_FOUND
                        .getMessage(MERCHANT_REQUEST_ID));

        assertEquals("PVS-102", NotFoundExceptionCode.VALIDATION_RULE_NOT_FOUND.getCode());
        assertEquals("Validation rule not found: " + RULE_ID,
                NotFoundExceptionCode.VALIDATION_RULE_NOT_FOUND.getMessage(RULE_ID));

        assertEquals("PVS-103", NotFoundExceptionCode.VALIDATION_RULE_PARAM_NOT_FOUND.getCode());
        assertEquals("Validation rule parameter not found: " + PARAMETER_ID,
                NotFoundExceptionCode.VALIDATION_RULE_PARAM_NOT_FOUND
                        .getMessage(PARAMETER_ID));
    }
}
