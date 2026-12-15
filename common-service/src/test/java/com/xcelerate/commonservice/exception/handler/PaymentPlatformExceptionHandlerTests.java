package com.xcelerate.commonservice.exception.handler;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.xcelerate.commonservice.exception.PaymentPlatformBusinessException;
import com.xcelerate.commonservice.exception.PaymentPlatformNotFoundException;
import com.xcelerate.commonservice.exception.PaymentPlatformSystemException;
import com.xcelerate.commonservice.exception.dto.ErrorResponse;

/**
 * Tests HTTP mappings for PaymentPlatform exceptions.
 */
class PaymentPlatformExceptionHandlerTests {

	private final PaymentPlatformExceptionHandler handler = new PaymentPlatformExceptionHandler();

	@Test
	void mapsBusinessExceptionToHttp400() {
		ResponseEntity<ErrorResponse> response = handler.handlePaymentPlatformBusinessException(
				new PaymentPlatformBusinessException("PVS-004", "Duplicate transaction reference."));

		assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
		assertEquals(new ErrorResponse("PVS-004", "Duplicate transaction reference."), response.getBody());
	}

	@Test
	void mapsNotFoundExceptionToHttp404() {
		ResponseEntity<ErrorResponse> response = handler.handlePaymentPlatformNotFoundException(
				new PaymentPlatformNotFoundException("PVS-102", "Validation rule not found: 12"));

		assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
		assertEquals(new ErrorResponse("PVS-102", "Validation rule not found: 12"), response.getBody());
	}

	@Test
	void mapsSystemExceptionToHttp500() {
		ResponseEntity<ErrorResponse> response = handler.handlePaymentPlatformSystemException(
				new PaymentPlatformSystemException("SYS-001", "Unexpected failure.",
						new IllegalStateException("Root cause")));

		assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
		assertEquals(new ErrorResponse("SYS-001", "Unexpected failure."), response.getBody());
	}
}
