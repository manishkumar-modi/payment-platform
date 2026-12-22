package com.xcelerate.commonservice.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import com.xcelerate.commonservice.exception.dto.ErrorDetail;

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
        assertEquals(List.of(), exception.getErrors());
    }

    @Test
    void formatsMultipleMessageArguments() {
        PaymentPlatformBusinessException exception = new PaymentPlatformBusinessException(
                TestExceptionCode.INVALID_FIELD, "email", "address");

        assertEquals("TEST-003", exception.getCode());
        assertEquals("Invalid email: address.", exception.getMessage());
    }

    @Test
    void constructsExceptionWithImmutableFieldErrors() {
        ErrorDetail detail = new ErrorDetail("user.email", "TEST-003", "Invalid email: address.");
        List<ErrorDetail> errors = new ArrayList<>(List.of(detail));
        PaymentPlatformBusinessException exception = new PaymentPlatformBusinessException(
                errors, TestExceptionCode.INVALID_FIELD, "email", "address");
        errors.clear();

        assertEquals("TEST-003", exception.getCode());
        assertEquals("Invalid email: address.", exception.getMessage());
        assertEquals(List.of(detail), exception.getErrors());
        assertThrows(UnsupportedOperationException.class,
                () -> exception.getErrors().add(detail));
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
