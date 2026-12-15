package com.xcelerate.commonservice.exception;

import lombok.Getter;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;

/**
 * PaymentPlatform exception representing a business-rule or input failure.
 */
@Slf4j
@Getter
@ToString(callSuper = true)
public class PaymentPlatformBusinessException extends PaymentPlatformException {

	/**
	 * Creates a PaymentPlatform business exception with an error code and message.
	 *
	 * @param code PaymentPlatform error code
	 * @param message description of the business failure
	 */
	public PaymentPlatformBusinessException(String code, String message) {
		super(code, message);
	}

	/**
	 * Creates a business exception from a shared exception-code definition.
	 *
	 * @param code exception code and message template
	 * @param messageArguments values used to format the message
	 */
	public PaymentPlatformBusinessException(PaymentPlatformExceptionCode code,
			Object... messageArguments) {
		super(code.getCode(), code.getMessage(messageArguments));
	}

}
