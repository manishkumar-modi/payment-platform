package com.xcelerate.commonservice.exception.handler;

import com.xcelerate.commonservice.exception.PaymentPlatformBusinessException;
import com.xcelerate.commonservice.exception.PaymentPlatformNotFoundException;
import com.xcelerate.commonservice.exception.PaymentPlatformSystemException;
import com.xcelerate.commonservice.exception.dto.ErrorResponse;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

/**
 * Maps PaymentPlatform business, not-found, and system exceptions to HTTP error responses.
 */
@Slf4j
@RestControllerAdvice
public class PaymentPlatformExceptionHandler extends ResponseEntityExceptionHandler {

	/**
	 * Handles a PaymentPlatformBusinessException with an HTTP 400 response.
	 *
	 * @param exception business exception to handle
	 * @return HTTP 400 response containing the PaymentPlatform error code and message
	 */
	@ExceptionHandler(PaymentPlatformBusinessException.class)
	public ResponseEntity<ErrorResponse> handlePaymentPlatformBusinessException(
			PaymentPlatformBusinessException exception) {
		log.error("Payment platform business exception: code={}, message={}",
				exception.getCode(), exception.getMessage());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				.body(new ErrorResponse(exception.getCode(), exception.getMessage()));
	}

	/**
	 * Handles a PaymentPlatformNotFoundException with an HTTP 404 response.
	 *
	 * @param exception not-found exception
	 * @return HTTP 404 response containing the PaymentPlatform error code and message
	 */
	@ExceptionHandler(PaymentPlatformNotFoundException.class)
	public ResponseEntity<ErrorResponse> handlePaymentPlatformNotFoundException(
			PaymentPlatformNotFoundException exception) {
		log.error("Payment platform not-found exception: code={}, message={}",
				exception.getCode(), exception.getMessage());
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.body(new ErrorResponse(exception.getCode(), exception.getMessage()));
	}

	/**
	 * Handles a PaymentPlatformSystemException with an HTTP 500 response.
	 *
	 * @param exception system exception to handle
	 * @return HTTP 500 response containing the PaymentPlatform error code and message
	 */
	@ExceptionHandler(PaymentPlatformSystemException.class)
	public ResponseEntity<ErrorResponse> handlePaymentPlatformSystemException(
			PaymentPlatformSystemException exception) {
		log.error("Payment platform system exception: code={}, message={}",
				exception.getCode(), exception.getMessage(), exception.getException());
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body(new ErrorResponse(exception.getCode(), exception.getMessage()));
	}

}
