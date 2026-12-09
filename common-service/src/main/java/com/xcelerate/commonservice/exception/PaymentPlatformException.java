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

	private final String code;
	private final String message;
	private final Exception exception;

	/**
	 * Creates a PaymentPlatform exception without an underlying cause.
	 *
	 * @param code PaymentPlatform error code
	 * @param message description of the error
	 */
	public PaymentPlatformException(String code, String message) {
		super(message);
		this.code = code;
		this.message = message;
		this.exception = null;
		log.error("Payment platform exception: code={}, message={}, exception={}",
				code, message, (Object) null);
	}

	/**
	 * Creates a PaymentPlatform exception with an underlying cause.
	 *
	 * @param code PaymentPlatform error code
	 * @param message description of the error
	 * @param exception underlying cause of the error
	 */
	public PaymentPlatformException(String code, String message, Exception exception) {
		super(message, exception);
		this.code = code;
		this.message = message;
		this.exception = exception;
		log.error("Payment platform exception: code={}, message={}, exception={}",
				code, message, exception == null ? null : exception.toString(), exception);
	}

}
