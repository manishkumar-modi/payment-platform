package com.xcelerate.paymentvalidationservice.exception;

import com.xcelerate.commonservice.exception.PaymentPlatformExceptionCode;

/**
 * Stable error codes for payment validation resources that cannot be found.
 */
public enum NotFoundExceptionCode implements PaymentPlatformExceptionCode {

    /** Error for a missing merchant payment request. */
    MERCHANT_PAYMENT_REQUEST_NOT_FOUND("PVS-101", "Merchant payment request not found: %s"),
    /** Error for a missing validation rule. */
    VALIDATION_RULE_NOT_FOUND("PVS-102", "Validation rule not found: %s"),
    /** Error for a missing validation rule parameter. */
    VALIDATION_RULE_PARAM_NOT_FOUND("PVS-103", "Validation rule parameter not found: %s");

    /** Stable external identifier for this missing resource. */
    private final String code;
    /** Format template for this missing resource's message. */
    private final String messageTemplate;

    NotFoundExceptionCode(final String errorCode, final String template) {
        this.code = errorCode;
        this.messageTemplate = template;
    }

    @Override
    public String getCode() {
        return code;
    }

    @Override
    public String getMessage(final Object... arguments) {
        return messageTemplate.formatted(arguments);
    }
}
