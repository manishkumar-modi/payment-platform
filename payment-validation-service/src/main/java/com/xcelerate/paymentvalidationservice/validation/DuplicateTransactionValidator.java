package com.xcelerate.paymentvalidationservice.validation;

import org.springframework.stereotype.Component;

import com.xcelerate.paymentvalidationservice.dto.request.PaymentRequest;
import com.xcelerate.paymentvalidationservice.persistence.crud.MerchantPaymentRequestCrud;
import com.xcelerate.paymentvalidationservice.validation.core.PaymentValidator;

import lombok.RequiredArgsConstructor;

/**
 * Rejects payment requests that reuse an existing merchant transaction reference.
 */
@Component
@RequiredArgsConstructor
public class DuplicateTransactionValidator implements PaymentValidator<PaymentRequest> {

	private final MerchantPaymentRequestCrud merchantPaymentRequestCrud;

	/**
	 * Returns the payment request type handled by this validator.
	 *
	 * @return {@link PaymentRequest}
	 */
	@Override
	public Class<PaymentRequest> getSupportedType() {
		return PaymentRequest.class;
	}

	/**
	 * Rejects requests with a missing or previously used transaction reference.
	 *
	 * @param paymentRequest payment request to validate
	 * @throws IllegalArgumentException if payment details or a unique transaction reference are missing
	 */
	@Override
	public void validate(PaymentRequest paymentRequest) {
		if (paymentRequest == null) {
			throw new IllegalArgumentException("Payment request is required.");
		}
		if (paymentRequest.getPayment() == null) {
			throw new IllegalArgumentException("Payment details are required.");
		}

		String transactionReference = paymentRequest.getPayment().getMerchantTransactionReference();
		if (transactionReference == null || transactionReference.isBlank()) {
			throw new IllegalArgumentException("Merchant transaction reference is required.");
		}
		if (merchantPaymentRequestCrud.findByMerchantTxnReference(transactionReference).isPresent()) {
			throw new IllegalArgumentException(
					"Merchant transaction reference already exists: " + transactionReference);
		}
	}
}
