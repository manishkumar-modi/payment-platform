package com.xcelerate.paymentvalidationservice.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Tests stable payment-validation not-found error codes and messages.
 */
class NotFoundExceptionCodeTests {

	@Test
	void providesStableCodesAndFormatsResourceIds() {
		assertEquals("PVS-101", NotFoundExceptionCode.MERCHANT_PAYMENT_REQUEST_NOT_FOUND.getCode());
		assertEquals("Merchant payment request not found: 12",
				NotFoundExceptionCode.MERCHANT_PAYMENT_REQUEST_NOT_FOUND.getMessage(12));

		assertEquals("PVS-102", NotFoundExceptionCode.VALIDATION_RULE_NOT_FOUND.getCode());
		assertEquals("Validation rule not found: 34",
				NotFoundExceptionCode.VALIDATION_RULE_NOT_FOUND.getMessage(34));

		assertEquals("PVS-103", NotFoundExceptionCode.VALIDATION_RULE_PARAM_NOT_FOUND.getCode());
		assertEquals("Validation rule parameter not found: 56",
				NotFoundExceptionCode.VALIDATION_RULE_PARAM_NOT_FOUND.getMessage(56));
	}
}
