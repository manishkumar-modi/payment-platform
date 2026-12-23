package com.xcelerate.paymentvalidationservice.validation.core;

/**
 * Defines a contract for a payment validator that supports requests of a specific type.
 *
 * @param <T> the type of request this payment validator supports
 */
public interface PaymentValidator<T> {

    /**
     * Returns the validation rule name configured in the database.
     *
     * @return database validator name
     */
    String getRuleName();

    /**
     * Returns the request type supported by this validator.
     *
     * @return the supported request class
     */
    Class<T> getSupportedType();

    /**
     * Returns the request field path associated with failures from this validator.
     *
     * @return the field path reported for validation failures
     */
    String getFieldName();

    /**
     * Checks whether this validator supports the specified request type.
     *
     * @param requestType the request class to check
     * @return {@code true} if the request type is supported
     */
    default boolean supports(final Class<?> requestType) {
        return requestType != null && getSupportedType().isAssignableFrom(requestType);
    }

    /**
     * Validates the supplied request.
     *
     * @param request the request to validate
     */
    void validate(T request);
}
