package com.xcelerate.paymentvalidationservice.validation.core;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.xcelerate.commonservice.exception.PaymentPlatformBusinessException;
import com.xcelerate.paymentvalidationservice.exception.BusinessExceptionCode;

import lombok.RequiredArgsConstructor;

/**
 * Coordinates all registered payment validators that support a request's type.
 */
@Component
@RequiredArgsConstructor
public class PaymentValidatorOrchestrator {

	private final List<PaymentValidator<?>> validators;

	/**
	 * Validates a request with every payment validator that supports its runtime type.
	 *
	 * @param request request to validate
	 * @throws PaymentPlatformBusinessException if the request is null or has validation errors
	 */
	public void validate(Object request) {
		if (request == null) {
			throw businessException(BusinessExceptionCode.REQUEST_REQUIRED);
		}

		List<String> validationErrors = new ArrayList<>();
		List<PaymentPlatformBusinessException> businessExceptions = new ArrayList<>();
		for (PaymentValidator<?> validator : validators) {
			if (validator.supports(request.getClass())) {
				try {
					execute(validator, request);
				} catch (PaymentPlatformBusinessException exception) {
					businessExceptions.add(exception);
					validationErrors.add(exception.getMessage());
				} catch (IllegalArgumentException exception) {
					validationErrors.add(exception.getMessage());
				}
			}
		}

		if (!validationErrors.isEmpty()) {
			if (validationErrors.size() == 1 && businessExceptions.size() == 1) {
				throw businessExceptions.get(0);
			}
			throw businessException(BusinessExceptionCode.REQUEST_VALIDATION_FAILED,
					request.getClass().getSimpleName(), String.join("; ", validationErrors));
		}
	}

	private PaymentPlatformBusinessException businessException(BusinessExceptionCode code, Object... messageArguments) {
		return new PaymentPlatformBusinessException(code.getCode(), code.getMessage(messageArguments));
	}

	/**
	 * Casts the request to the validator's declared type and invokes it.
	 *
	 * @param <T> validator request type
	 * @param validator payment validator to execute
	 * @param request request instance supported by the validator
	 */
	private <T> void execute(PaymentValidator<T> validator, Object request) {
		validator.validate(validator.getSupportedType().cast(request));
	}
}
