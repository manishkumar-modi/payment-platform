package com.xcelerate.commonservice.exception;

/**
 * PaymentPlatform exception representing a requested resource that does not exist.
 */
public class PaymentPlatformNotFoundException extends PaymentPlatformException {

	/**
	 * Creates a not-found exception with an explicit error code and message.
	 *
	 * @param code PaymentPlatform error code
	 * @param message description of the missing resource
	 */
	public PaymentPlatformNotFoundException(String code, String message) {
		super(code, message);
	}

	/**
	 * Creates a not-found exception from a shared exception-code definition.
	 *
	 * @param code not-found exception code and message template
	 * @param messageArguments values used to format the message
	 */
	public PaymentPlatformNotFoundException(PaymentPlatformExceptionCode code,
			Object... messageArguments) {
		super(code.getCode(), code.getMessage(messageArguments));
	}
}
