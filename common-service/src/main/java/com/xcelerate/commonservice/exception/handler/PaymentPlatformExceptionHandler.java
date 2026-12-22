package com.xcelerate.commonservice.exception.handler;

import java.time.Instant;
import java.util.List;

import jakarta.servlet.http.HttpServletRequest;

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
 * Maps PaymentPlatform exceptions to error responses with request metadata and
 * field-level errors when available.
 */
@Slf4j
@RestControllerAdvice
public class PaymentPlatformExceptionHandler extends ResponseEntityExceptionHandler {

    /**
     * Handles a PaymentPlatformBusinessException with an HTTP 400 response, including validation
     * details when present.
     *
     * @param exception business exception to handle
     * @param request current HTTP request
     * @return HTTP 400 response with timestamp, path, status, code, message, and validation errors
     */
    @ExceptionHandler(PaymentPlatformBusinessException.class)
    public ResponseEntity<ErrorResponse> handlePaymentPlatformBusinessException(
            final PaymentPlatformBusinessException exception,
            final HttpServletRequest request) {
        log.error("Payment platform business exception: code={}, message={}",
                exception.getCode(), exception.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponse(Instant.now().toString(), request.getRequestURI(),
                        HttpStatus.BAD_REQUEST.value(),
                        HttpStatus.BAD_REQUEST.getReasonPhrase(),
                        exception.getCode(), exception.getMessage(), exception.getErrors()));
    }

    /**
     * Handles a PaymentPlatformNotFoundException with an HTTP 404 response.
     *
     * @param exception not-found exception
     * @param request current HTTP request
     * @return HTTP 404 response with timestamp, path, status, code, and message
     */
    @ExceptionHandler(PaymentPlatformNotFoundException.class)
    public ResponseEntity<ErrorResponse> handlePaymentPlatformNotFoundException(
            final PaymentPlatformNotFoundException exception,
            final HttpServletRequest request) {
        log.error("Payment platform not-found exception: code={}, message={}",
                exception.getCode(), exception.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(Instant.now().toString(), request.getRequestURI(),
                        HttpStatus.NOT_FOUND.value(),
                        HttpStatus.NOT_FOUND.getReasonPhrase(),
                        exception.getCode(), exception.getMessage(), List.of()));
    }

    /**
     * Handles a PaymentPlatformSystemException with an HTTP 500 response.
     *
     * @param exception system exception to handle
     * @param request current HTTP request
     * @return HTTP 500 response with timestamp, path, status, code, and message
     */
    @ExceptionHandler(PaymentPlatformSystemException.class)
    public ResponseEntity<ErrorResponse> handlePaymentPlatformSystemException(
            final PaymentPlatformSystemException exception,
            final HttpServletRequest request) {
        log.error("Payment platform system exception: code={}, message={}",
                exception.getCode(), exception.getMessage(), exception.getException());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErrorResponse(Instant.now().toString(), request.getRequestURI(),
                        HttpStatus.INTERNAL_SERVER_ERROR.value(),
                        HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
                        exception.getCode(), exception.getMessage(),
                        List.of()));
    }

}
