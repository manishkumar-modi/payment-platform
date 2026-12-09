package com.xcelerate.commonservice.exception.dto;

/**
 * API response containing a PaymentPlatform error code and message.
 */
public record ErrorResponse(String code, String message) {
}
