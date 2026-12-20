package com.xcelerate.paymentvalidationservice.service;

import org.springframework.stereotype.Service;

import com.xcelerate.paymentvalidationservice.dto.request.PaymentRequest;
import com.xcelerate.paymentvalidationservice.persistence.crud.MerchantPaymentRequestCrud;
import com.xcelerate.paymentvalidationservice.persistence.entity.MerchantPaymentRequest;
import com.xcelerate.paymentvalidationservice.persistence.mapper.MerchantPaymentRequestMapper;
import com.xcelerate.paymentvalidationservice.validation.core.PaymentValidatorOrchestrator;

import lombok.RequiredArgsConstructor;

/**
 * Runs every payment validator that supports payment requests.
 */
@Service
@RequiredArgsConstructor
public class PaymentValidationService {

	private final PaymentValidatorOrchestrator paymentValidatorOrchestrator;
	private final MerchantPaymentRequestCrud merchantPaymentRequestCrud;
	private final MerchantPaymentRequestMapper merchantPaymentRequestMapper;

	/**
	 * Validates a payment request and persists it after validation succeeds.
	 *
	 * @param paymentRequest payment request to validate
	 */
	public void paymentRequestValidate(PaymentRequest paymentRequest) {
		// Validate the payment request with all registered validators
		paymentValidatorOrchestrator.validate(paymentRequest);
		// Persist the payment request after validation
		MerchantPaymentRequest merchantPaymentRequest = merchantPaymentRequestMapper.toEntity(paymentRequest);
		merchantPaymentRequestCrud.create(merchantPaymentRequest);
	}
}
