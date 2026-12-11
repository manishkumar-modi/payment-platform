package com.xcelerate.paymentvalidationservice.service;

import org.springframework.stereotype.Service;

import com.xcelerate.paymentvalidationservice.dto.request.PaymentRequest;
import com.xcelerate.paymentvalidationservice.validation.core.PaymentValidatorOrchestrator;

import lombok.RequiredArgsConstructor;

/**
 * Runs every payment validator that supports payment requests.
 */
@Service
@RequiredArgsConstructor
public class PaymentValidationService {

	private final PaymentValidatorOrchestrator paymentValidatorOrchestrator;

	/**
	 * Validates a payment request with all registered payment validators that support its type.
	 *
	 * @param paymentRequest payment request to validate
	 */
	public void paymentRequestValidate(PaymentRequest paymentRequest) {
		paymentValidatorOrchestrator.validate(paymentRequest);
	}
}
