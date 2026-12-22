package com.xcelerate.commonservice.exception;

import lombok.Getter;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;

/**
 * Base PaymentPlatform exception carrying an error code and optional cause.
 */
@Slf4j
@Getter
@ToString(callSuper = true)
public class PaymentPlatformException extends RuntimeException {

    /** Stable external identifier for this exception. */
    private final String code;
    /** Human-readable description of this exception. */
    private final String message;
    /** Underlying cause, if one was supplied. */
    private final Exception exception;

    /**
     * Creates a PaymentPlatform exception without an underlying cause.
     *
     * @param errorCode PaymentPlatform error code
     * @param errorMessage description of the error
     */
    public PaymentPlatformException(final String errorCode, final String errorMessage) {
        super(errorMessage);
        this.code = errorCode;
        this.message = errorMessage;
        this.exception = null;
        log.error("Payment platform exception: code={}, message={}, exception={}",
                errorCode, errorMessage, (Object) null);
    }

    /**
     * Creates a PaymentPlatform exception with an underlying cause.
     *
     * @param errorCode PaymentPlatform error code
     * @param errorMessage description of the error
     * @param cause underlying cause of the error
     */
    public PaymentPlatformException(final String errorCode, final String errorMessage,
            final Exception cause) {
        super(errorMessage, cause);
        this.code = errorCode;
        this.message = errorMessage;
        this.exception = cause;
        log.error("Payment platform exception: code={}, message={}, exception={}",
                errorCode, errorMessage, cause == null ? null : cause.toString(), cause);
    }

}
