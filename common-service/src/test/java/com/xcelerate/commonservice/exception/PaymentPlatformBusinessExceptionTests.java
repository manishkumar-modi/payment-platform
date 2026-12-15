package com.xcelerate.commonservice.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

/**
 * Tests construction of PaymentPlatform business exceptions.
 */
class PaymentPlatformBusinessExceptionTests {

	@Test
	void constructsExceptionFromCodeAndFormatsMessageArguments() {
		PaymentPlatformBusinessException exception = new PaymentPlatformBusinessException(
				TestExceptionCode.FAILURE, "input");

		assertEquals("TEST-001", exception.getCode());
		assertEquals("Invalid input: input", exception.getMessage());
	}

	@Test
	void constructsExceptionFromCodeWithoutMessageArguments() {
		PaymentPlatformBusinessException exception = new PaymentPlatformBusinessException(
				TestExceptionCode.REQUEST_REQUIRED);

		assertEquals("TEST-002", exception.getCode());
		assertEquals("Request is required.", exception.getMessage());
	}

	@Test
	void formatsMultipleMessageArguments() {
		PaymentPlatformBusinessException exception = new PaymentPlatformBusinessException(
				TestExceptionCode.INVALID_FIELD, "email", "address");

		assertEquals("TEST-003", exception.getCode());
		assertEquals("Invalid email: address.", exception.getMessage());
	}

	@Test
	void constructsExceptionFromExplicitCodeAndMessage() {
		PaymentPlatformBusinessException exception = new PaymentPlatformBusinessException(
				"TEST-004", "Explicit failure.");

		assertEquals("TEST-004", exception.getCode());
		assertEquals("Explicit failure.", exception.getMessage());
	}

	@Test
	void constructsSystemExceptionWithoutCause() {
		PaymentPlatformSystemException exception = new PaymentPlatformSystemException(
				"SYS-001", "System failure.", null);

		assertEquals("SYS-001", exception.getCode());
		assertNull(exception.getException());
	}

	private enum TestExceptionCode implements PaymentPlatformExceptionCode {
		FAILURE("TEST-001", "Invalid input: %s"),
		REQUEST_REQUIRED("TEST-002", "Request is required."),
		INVALID_FIELD("TEST-003", "Invalid %s: %s.");

		private final String code;
		private final String messageTemplate;

		TestExceptionCode(String code, String messageTemplate) {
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
}
