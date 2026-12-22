package com.xcelerate.commonservice.exception;

/**
 * Defines a stable PaymentPlatform error code and message template.
 */
public interface PaymentPlatformExceptionCode {

    /**
     * Returns the stable external identifier for this error.
     *
     * @return error code
     */
    String getCode();

    /**
     * Formats this error's message using the supplied arguments.
     *
     * @param arguments values inserted into the message template
     * @return formatted error message
     */
    String getMessage(Object... arguments);
}
