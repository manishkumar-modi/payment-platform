package com.xcelerate.commonservice.exception;

/**
 * Defines a stable PaymentPlatform error code and message template.
 */
public interface PaymentPlatformExceptionCode {

	String getCode();

	String getMessage(Object... arguments);
}
