package com.xcelerate.commonservice.exception.dto;

/**
 * Describes a specific field validation failure.
 *
 * @param field request field path associated with the failure
 * @param code stable code identifying the validation failure
 * @param message human-readable description of the failure
 */
public record ErrorDetail(String field, String code, String message) {
}
