package com.xcelerate.paymentvalidationservice.exception;

import com.xcelerate.commonservice.exception.PaymentPlatformExceptionCode;

/**
 * Stable error codes for payment validation business failures.
 */
public enum BusinessExceptionCode implements PaymentPlatformExceptionCode {

    /** Error for a missing payment request. */
    REQUEST_REQUIRED("PVS-001", "Request is required."),
    /** Error for a request rejected by one or more validators. */
    REQUEST_VALIDATION_FAILED("PVS-002", "Request validation failed for %s."),
    /** Error for missing payment details. */
    PAYMENT_DETAILS_REQUIRED("PVS-003", "Payment details are required."),
    /** Error for missing user details. */
    USER_DETAILS_REQUIRED("PVS-004", "User details are required."),

    /** Error for a missing merchant transaction reference. */
    MERCHANT_TRANSACTION_REFERENCE_REQUIRED("PVS-011", "Merchant transaction reference is required."),
    /** Error for a previously used merchant transaction reference. */
    DUPLICATE_MERCHANT_TRANSACTION_REFERENCE("PVS-012", "Merchant transaction reference already exists: %s");

    /** Stable external identifier for this validation failure. */
    private final String code;
    /** Format template for this validation failure's message. */
    private final String messageTemplate;

    /**
     * Defines a stable code and message template for a payment-validation business failure.
     *
     * @param errorCode stable error code
     * @param template message template formatted when the error is raised
     */
    BusinessExceptionCode(final String errorCode, final String template) {
        this.code = errorCode;
        this.messageTemplate = template;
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
    public String getMessage(final Object... arguments) {
        return messageTemplate.formatted(arguments);
    }
}
