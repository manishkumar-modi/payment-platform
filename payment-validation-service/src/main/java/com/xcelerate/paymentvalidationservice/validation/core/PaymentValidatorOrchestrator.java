package com.xcelerate.paymentvalidationservice.validation.core;

import java.util.ArrayList;
import java.util.List;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import com.xcelerate.commonservice.exception.PaymentPlatformBusinessException;
import com.xcelerate.commonservice.exception.dto.ErrorDetail;
import com.xcelerate.paymentvalidationservice.exception.BusinessExceptionCode;
import com.xcelerate.paymentvalidationservice.persistence.crud.ValidationRuleCrud;

import lombok.RequiredArgsConstructor;

/**
 * Coordinates all registered payment validators that support a request's type.
 */
@Component
@RequiredArgsConstructor
public class PaymentValidatorOrchestrator {

    /** Validators available to process payment requests. */
    private final List<PaymentValidator<?>> validators;
    /** CRUD operations used to retrieve active validation rules. */
    private final ValidationRuleCrud validationRuleCrud;
    /** Active validators sorted by database priority, loaded once during startup. */
    private List<PaymentValidator<?>> activeValidators = List.of();

    @PostConstruct
    final void loadActiveRules() {
        activeValidators = validationRuleCrud.findActiveValidatorNames().stream()
                .flatMap(ruleName -> validators.stream()
                        .filter(validator -> ruleName.equals(validator.getRuleName())))
                .toList();
    }

    /**
     * Runs every validator that supports the request type and aggregates business validation
     * failures as field-level error details.
     *
     * @param request request to validate
     * @throws PaymentPlatformBusinessException if the request is null or one or more validators fail
     * @throws IllegalArgumentException if a validator throws an argument error
     */
    public void validate(final Object request) {
        if (request == null) {
            throw new PaymentPlatformBusinessException(BusinessExceptionCode.REQUEST_REQUIRED);
        }

        List<ErrorDetail> errorDetails = new ArrayList<>();
        for (final PaymentValidator<?> validator : activeValidators) {
            if (validator.supports(request.getClass())) {
                try {
                    execute(validator, request);
                } catch (PaymentPlatformBusinessException exception) {
                    errorDetails.add(new ErrorDetail(validator.getFieldName(),
                            exception.getCode(), exception.getMessage()));
                }
            }
        }

        if (!errorDetails.isEmpty()) {
            throw new PaymentPlatformBusinessException(
                    errorDetails, BusinessExceptionCode.REQUEST_VALIDATION_FAILED,
                    request.getClass().getSimpleName());
        }
    }

    /**
     * Casts the request to the validator's supported type and invokes its validation logic.
     *
     * @param <T> validator request type
     * @param validator payment validator to execute
     * @param request request instance supported by the validator
     * @throws ClassCastException if the request is not an instance of the validator's type
     * @throws IllegalArgumentException if the validator rejects the request with an argument error
     */
    private static <T> void execute(final PaymentValidator<T> validator,
            final Object request) {
        validator.validate(validator.getSupportedType().cast(request));
    }
}
