package com.xcelerate.commonservice.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Tests construction of PaymentPlatform not-found exceptions.
 */
class PaymentPlatformNotFoundExceptionTests {

	@Test
	void constructsExceptionFromCodeAndFormatsMessageArguments() {
		PaymentPlatformNotFoundException exception = new PaymentPlatformNotFoundException(
				TestExceptionCode.RESOURCE_NOT_FOUND, 42);

		assertEquals("TEST-101", exception.getCode());
		assertEquals("Resource not found: 42", exception.getMessage());
	}

	@Test
	void constructsExceptionFromCodeWithoutMessageArguments() {
		PaymentPlatformNotFoundException exception = new PaymentPlatformNotFoundException(
				TestExceptionCode.RESOURCE_REQUIRED);

		assertEquals("TEST-102", exception.getCode());
		assertEquals("Required resource was not found.", exception.getMessage());
	}

	@Test
	void constructsExceptionFromExplicitCodeAndMessage() {
		PaymentPlatformNotFoundException exception = new PaymentPlatformNotFoundException(
				"TEST-103", "Explicit resource-not-found failure.");

		assertEquals("TEST-103", exception.getCode());
		assertEquals("Explicit resource-not-found failure.", exception.getMessage());
	}

	private enum TestExceptionCode implements PaymentPlatformExceptionCode {
		RESOURCE_NOT_FOUND("TEST-101", "Resource not found: %d"),
		RESOURCE_REQUIRED("TEST-102", "Required resource was not found.");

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
