package com.xcelerate.paymentvalidationservice.exception;

import com.xcelerate.commonservice.exception.PaymentPlatformExceptionCode;

/**
 * Stable error codes for payment validation business failures.
 */
public enum BusinessExceptionCode implements PaymentPlatformExceptionCode {

	// Error codes for request validation failures
	REQUEST_REQUIRED("PVS-001", "Request is required."),
	REQUEST_VALIDATION_FAILED("PVS-002", "Request validation failed for %s."),
	PAYMENT_DETAILS_REQUIRED("PVS-003", "Payment details are required."),
	USER_DETAILS_REQUIRED("PVS-004", "User details are required."),

	// Error codes for field-level validation failures
	MERCHANT_TRANSACTION_REFERENCE_REQUIRED("PVS-011", "Merchant transaction reference is required."),
	DUPLICATE_MERCHANT_TRANSACTION_REFERENCE("PVS-012", "Merchant transaction reference already exists: %s");

	private final String code;
	private final String messageTemplate;

	/**
	 * Defines a stable code and message template for a payment-validation business failure.
	 *
	 * @param code stable error code
	 * @param messageTemplate message template formatted when the error is raised
	 */
	BusinessExceptionCode(String code, String messageTemplate) {
		this.code = code;
		this.messageTemplate = messageTemplate;
	}

	/**
	 * Returns this error's stable code.
	 *
	 * @return stable error code
	 */
	@Override
	public String getCode() {
		return code;
	}

	/**
	 * Formats this error's message template using the supplied arguments.
	 *
	 * @param arguments values to substitute into the message template
	 * @return formatted error message
	 */
	@Override
	public String getMessage(Object... arguments) {
		return messageTemplate.formatted(arguments);
	}
}
