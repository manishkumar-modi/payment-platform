package com.xcelerate.commonservice.exception.dto;

import java.util.List;

/**
 * API response containing PaymentPlatform error details and request metadata.
 *
 * @param timestamp time the error response was created in ISO-8601 format
 * @param path request URI that produced the error
 * @param status HTTP status code
 * @param error HTTP status reason phrase
 * @param code stable PaymentPlatform error code
 * @param message summary of the error
 * @param errors field-level validation details, or an empty list when not
 *               applicable
 */
public record ErrorResponse(String timestamp, String path, int status, String error,
        String code, String message, List<ErrorDetail> errors) {

    /**
     * Creates a response with an immutable copy of its validation errors.
     *
     * @param timestamp time the error response was created in ISO-8601 format
     * @param path request URI that produced the error
     * @param status HTTP status code
     * @param error HTTP status reason phrase
     * @param code stable PaymentPlatform error code
     * @param message summary of the error
     * @param errors field-level validation details
     */
    public ErrorResponse {
        errors = List.copyOf(errors);
    }
}
