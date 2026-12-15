package com.xcelerate.paymentvalidationservice.exception;

import com.xcelerate.commonservice.exception.PaymentPlatformExceptionCode;

/**
 * Stable error codes for payment validation resources that cannot be found.
 */
public enum NotFoundExceptionCode implements PaymentPlatformExceptionCode {

	MERCHANT_PAYMENT_REQUEST_NOT_FOUND("PVS-101", "Merchant payment request not found: %s"),
	VALIDATION_RULE_NOT_FOUND("PVS-102", "Validation rule not found: %s"),
	VALIDATION_RULE_PARAM_NOT_FOUND("PVS-103", "Validation rule parameter not found: %s");

	private final String code;
	private final String messageTemplate;

	NotFoundExceptionCode(String code, String messageTemplate) {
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
