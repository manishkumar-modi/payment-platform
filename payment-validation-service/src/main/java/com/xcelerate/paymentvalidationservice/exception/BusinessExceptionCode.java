package com.xcelerate.paymentvalidationservice.exception;

import com.xcelerate.commonservice.exception.PaymentPlatformExceptionCode;

/**
 * Stable error codes for payment validation business failures.
 */
public enum BusinessExceptionCode implements PaymentPlatformExceptionCode {

	REQUEST_REQUIRED("PVS-001", "Request is required."),
	PAYMENT_DETAILS_REQUIRED("PVS-002", "Payment details are required."),
	MERCHANT_TRANSACTION_REFERENCE_REQUIRED("PVS-003", "Merchant transaction reference is required."),
	DUPLICATE_MERCHANT_TRANSACTION_REFERENCE("PVS-004", "Merchant transaction reference already exists: %s"),
	REQUEST_VALIDATION_FAILED("PVS-005", "Request validation failed for %s: %s");

	private final String code;
	private final String messageTemplate;

	BusinessExceptionCode(String code, String messageTemplate) {
		this.code = code;
		this.messageTemplate = messageTemplate;
	}

	@Override
	public String getCode() {
		return code;
	}

	@Override
	public String getMessage(Object... arguments) {
		return messageTemplate.formatted(arguments);
	}
}
