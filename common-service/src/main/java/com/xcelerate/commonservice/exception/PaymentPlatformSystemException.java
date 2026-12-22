package com.xcelerate.commonservice.exception;

import lombok.Getter;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;

/**
 * PaymentPlatform exception representing an unexpected system-level failure.
 */
@Slf4j
@Getter
@ToString(callSuper = true)
public class PaymentPlatformSystemException extends PaymentPlatformException {

    /**
     * Creates a PaymentPlatform system exception with an error code, message, and cause.
     *
     * @param code PaymentPlatform error code
     * @param message description of the system failure
     * @param exception underlying cause of the failure
     */
    public PaymentPlatformSystemException(final String code, final String message,
            final Exception exception) {
        super(code, message, exception);
    }

}   
