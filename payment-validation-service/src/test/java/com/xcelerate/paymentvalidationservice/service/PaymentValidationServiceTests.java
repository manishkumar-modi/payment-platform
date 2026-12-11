package com.xcelerate.paymentvalidationservice.service;

import static org.junit.jupiter.api.Assertions.assertSame;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

import org.junit.jupiter.api.Test;

import com.xcelerate.paymentvalidationservice.dto.request.PaymentRequest;
import com.xcelerate.paymentvalidationservice.validation.core.PaymentValidator;
import com.xcelerate.paymentvalidationservice.validation.core.PaymentValidatorOrchestrator;

/**
 * Tests orchestration of payment validators supporting payment request DTOs.
 */
class PaymentValidationServiceTests {

	@Test
	void delegatesPaymentRequestToOrchestrator() {
		AtomicReference<PaymentRequest> validatedRequest = new AtomicReference<>();
		PaymentValidator<PaymentRequest> validator = new PaymentValidator<>() {
			@Override
			public Class<PaymentRequest> getSupportedType() {
				return PaymentRequest.class;
			}

			@Override
			public void validate(PaymentRequest paymentRequest) {
				validatedRequest.set(paymentRequest);
			}
		};
		PaymentRequest paymentRequest = new PaymentRequest();
		PaymentValidationService service = new PaymentValidationService(
				new PaymentValidatorOrchestrator(List.of(validator)));

		service.paymentRequestValidate(paymentRequest);

		assertSame(paymentRequest, validatedRequest.get());
	}
}
