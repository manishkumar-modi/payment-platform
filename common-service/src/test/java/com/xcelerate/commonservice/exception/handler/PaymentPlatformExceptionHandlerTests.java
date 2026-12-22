package com.xcelerate.commonservice.exception.handler;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockHttpServletRequest;

import com.xcelerate.commonservice.exception.PaymentPlatformBusinessException;
import com.xcelerate.commonservice.exception.PaymentPlatformExceptionCode;
import com.xcelerate.commonservice.exception.PaymentPlatformNotFoundException;
import com.xcelerate.commonservice.exception.PaymentPlatformSystemException;
import com.xcelerate.commonservice.exception.dto.ErrorDetail;
import com.xcelerate.commonservice.exception.dto.ErrorResponse;

/**
 * Tests HTTP mappings for PaymentPlatform exceptions.
 */
class PaymentPlatformExceptionHandlerTests {

    /** Handler instance under test. */
    private final PaymentPlatformExceptionHandler handler = new PaymentPlatformExceptionHandler();

    /** Expected status code for a business failure. */
    private static final int BAD_REQUEST_STATUS = HttpStatus.BAD_REQUEST.value();
    /** Expected status code for a missing resource. */
    private static final int NOT_FOUND_STATUS = HttpStatus.NOT_FOUND.value();
    /** Expected status code for a system failure. */
    private static final int INTERNAL_ERROR_STATUS =
            HttpStatus.INTERNAL_SERVER_ERROR.value();

    @Test
    void mapsBusinessExceptionToHttp400() {
        MockHttpServletRequest request = request("/payments");
        ResponseEntity<ErrorResponse> response = handler.handlePaymentPlatformBusinessException(
                new PaymentPlatformBusinessException(
                        List.of(), TestBusinessExceptionCode.DUPLICATE_REFERENCE),
                request);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals(BAD_REQUEST_STATUS, response.getBody().status());
        assertEquals("Bad Request", response.getBody().error());
        assertEquals("/payments", response.getBody().path());
        assertEquals("PVS-012", response.getBody().code());
        assertEquals("Duplicate transaction reference.", response.getBody().message());
        assertEquals(List.of(), response.getBody().errors());
        assertNotNull(response.getBody().timestamp());
    }

    @Test
    void includesFieldErrorsInBusinessExceptionResponse() {
        ErrorDetail detail = new ErrorDetail(
                "payment.merchantTransactionReference", "PVS-005", "Reference already exists.");
        ResponseEntity<ErrorResponse> response = handler.handlePaymentPlatformBusinessException(
                new PaymentPlatformBusinessException(
                        List.of(detail), TestBusinessExceptionCode.VALIDATION_FAILED),
                request("/payments"));

        assertEquals(List.of(detail), response.getBody().errors());
    }

    @Test
    void mapsNotFoundExceptionToHttp404() {
        ResponseEntity<ErrorResponse> response = handler.handlePaymentPlatformNotFoundException(
                new PaymentPlatformNotFoundException("PVS-102", "Validation rule not found: 12"),
                request("/validation-rules/12"));

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals(NOT_FOUND_STATUS, response.getBody().status());
        assertEquals("Not Found", response.getBody().error());
        assertEquals("/validation-rules/12", response.getBody().path());
    }

    @Test
    void mapsSystemExceptionToHttp500() {
        ResponseEntity<ErrorResponse> response = handler.handlePaymentPlatformSystemException(
                new PaymentPlatformSystemException("SYS-001", "Unexpected failure.",
                        new IllegalStateException("Root cause")),
                request("/payments"));

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertEquals(INTERNAL_ERROR_STATUS, response.getBody().status());
        assertEquals("Internal Server Error", response.getBody().error());
    }

    private MockHttpServletRequest request(final String path) {
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setRequestURI(path);
        return request;
    }

    private enum TestBusinessExceptionCode implements PaymentPlatformExceptionCode {
        DUPLICATE_REFERENCE("PVS-012", "Duplicate transaction reference."),
        VALIDATION_FAILED("PVS-002", "Request validation failed for PaymentRequest."),
        USER_DETAILS_REQUIRED("PVS-004", "User details are required.");

        /** Stable error identifier used by these tests. */
        private final String code;
        /** Error message returned by the test code. */
        private final String message;

        TestBusinessExceptionCode(final String errorCode, final String errorMessage) {
            this.code = errorCode;
            this.message = errorMessage;
        }

        @Override
        public String getCode() {
            return code;
        }

        @Override
        public String getMessage(final Object... arguments) {
            return message.formatted(arguments);
        }
    }
}
