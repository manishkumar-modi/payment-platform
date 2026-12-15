package com.xcelerate.paymentvalidationservice.validation.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import org.junit.jupiter.api.Test;

import com.xcelerate.commonservice.exception.PaymentPlatformBusinessException;
import com.xcelerate.paymentvalidationservice.dto.request.PaymentRequest;
import com.xcelerate.paymentvalidationservice.exception.BusinessExceptionCode;

/**
 * Tests request validation orchestration and error handling.
 */
class PaymentValidatorOrchestratorTests {

	@Test
	void runsSupportedValidatorsAndCollectsValidationFailures() {
		AtomicInteger validationCount = new AtomicInteger();
		PaymentValidator<PaymentRequest> firstValidator = paymentRequestValidator(() -> {
			validationCount.incrementAndGet();
			throw new IllegalArgumentException("First name is invalid.");
		});
		PaymentValidator<PaymentRequest> secondValidator = paymentRequestValidator(() -> {
			validationCount.incrementAndGet();
			throw new IllegalArgumentException("Currency is invalid.");
		});
		PaymentValidator<String> unrelatedValidator = new PaymentValidator<>() {
			@Override
			public Class<String> getSupportedType() {
				return String.class;
			}

			@Override
			public void validate(String request) {
				throw new AssertionError("Payment validator for String must not run.");
			}
		};
		PaymentValidatorOrchestrator orchestrator = new PaymentValidatorOrchestrator(
				List.of(firstValidator, secondValidator, unrelatedValidator));

		PaymentPlatformBusinessException exception = assertThrows(PaymentPlatformBusinessException.class,
				() -> orchestrator.validate(new PaymentRequest()));

		assertEquals(2, validationCount.get());
		assertEquals(BusinessExceptionCode.REQUEST_VALIDATION_FAILED.getCode(), exception.getCode());
		assertEquals("Request validation failed for PaymentRequest: First name is invalid.; Currency is invalid.",
				exception.getMessage());
	}

	@Test
	void rejectsNullRequestWithRequestRequiredCode() {
		PaymentValidatorOrchestrator orchestrator = new PaymentValidatorOrchestrator(List.of());

		PaymentPlatformBusinessException exception = assertThrows(PaymentPlatformBusinessException.class,
				() -> orchestrator.validate(null));

		assertEquals(BusinessExceptionCode.REQUEST_REQUIRED.getCode(), exception.getCode());
	}

	@Test
	void preservesSingleBusinessErrorCode() {
		PaymentPlatformBusinessException validationFailure = new PaymentPlatformBusinessException(
				BusinessExceptionCode.DUPLICATE_MERCHANT_TRANSACTION_REFERENCE.getCode(),
				"Merchant transaction reference already exists.");
		PaymentValidator<PaymentRequest> validator = paymentRequestValidator(() -> {
			throw validationFailure;
		});
		PaymentValidatorOrchestrator orchestrator = new PaymentValidatorOrchestrator(List.of(validator));

		PaymentPlatformBusinessException exception = assertThrows(PaymentPlatformBusinessException.class,
				() -> orchestrator.validate(new PaymentRequest()));

		assertEquals(validationFailure.getCode(), exception.getCode());
		assertEquals(validationFailure.getMessage(), exception.getMessage());
	}

	@Test
	void wrapsSingleIllegalArgumentFailureAsRequestValidationFailure() {
		PaymentValidator<PaymentRequest> validator = paymentRequestValidator(
				() -> {
					throw new IllegalArgumentException("Currency is invalid.");
				});
		PaymentValidatorOrchestrator orchestrator = new PaymentValidatorOrchestrator(List.of(validator));

		PaymentPlatformBusinessException exception = assertThrows(PaymentPlatformBusinessException.class,
				() -> orchestrator.validate(new PaymentRequest()));

		assertEquals(BusinessExceptionCode.REQUEST_VALIDATION_FAILED.getCode(), exception.getCode());
		assertEquals("Request validation failed for PaymentRequest: Currency is invalid.",
				exception.getMessage());
	}

	private PaymentValidator<PaymentRequest> paymentRequestValidator(Runnable action) {
		return new PaymentValidator<>() {
			@Override
			public Class<PaymentRequest> getSupportedType() {
				return PaymentRequest.class;
			}

			@Override
			public void validate(PaymentRequest request) {
				action.run();
			}
		};
	}
}
