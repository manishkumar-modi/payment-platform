package com.xcelerate.commonservice.exception;

import java.util.List;

import com.xcelerate.commonservice.exception.dto.ErrorDetail;

import lombok.Getter;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;

/**
 * PaymentPlatform exception representing a business-rule or input failure.
 */
@Slf4j
@Getter
@ToString(callSuper = true)
public class PaymentPlatformBusinessException extends PaymentPlatformException {

    /**
     * Field-level details associated with this business failure, if any.
     */
    private final List<ErrorDetail> errors;

    /**
     * Creates a business exception with field-level details and a formatted message.
     *
     * @param errorDetails field-level validation details to include with the exception
     * @param code shared error code and message template
     * @param messageArguments values used to format the message template
     */
    public PaymentPlatformBusinessException(final List<ErrorDetail> errorDetails,
            final PaymentPlatformExceptionCode code, final Object... messageArguments) {
        super(code.getCode(), code.getMessage(messageArguments));
        this.errors = List.copyOf(errorDetails);
    }

    /**
     * Creates a business exception from a shared exception-code definition.
     *
     * @param code exception code and message template
     * @param messageArguments values used to format the message
     */
    public PaymentPlatformBusinessException(final PaymentPlatformExceptionCode code,
            final Object... messageArguments) {
        super(code.getCode(), code.getMessage(messageArguments));
        this.errors = List.of();
    }

}
