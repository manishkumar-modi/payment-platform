package com.xcelerate.commonservice.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Tests construction of PaymentPlatform not-found exceptions.
 */
class PaymentPlatformNotFoundExceptionTests {

    /** Resource identifier used to verify message formatting. */
    private static final int RESOURCE_ID = 42;

    @Test
    void constructsExceptionFromCodeAndFormatsMessageArguments() {
        PaymentPlatformNotFoundException exception = new PaymentPlatformNotFoundException(
                TestExceptionCode.RESOURCE_NOT_FOUND, RESOURCE_ID);

        assertEquals("TEST-101", exception.getCode());
        assertEquals("Resource not found: " + RESOURCE_ID, exception.getMessage());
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

        /** Stable error identifier used by these tests. */
        private final String code;
        /** Formatted message template used by these tests. */
        private final String messageTemplate;

        TestExceptionCode(final String errorCode, final String template) {
            this.code = errorCode;
            this.messageTemplate = template;
        }

        @Override
        public String getCode() {
            return code;
        }

        @Override
        public String getMessage(final Object... arguments) {
            return messageTemplate.formatted(arguments);
        }
    }
}
