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

    /** Coordinates applicable validators for each request. */
    private final PaymentValidatorOrchestrator paymentValidatorOrchestrator;
    /** Persists payment requests after successful validation. */
    private final MerchantPaymentRequestCrud merchantPaymentRequestCrud;
    /** Maps request data to its persistence representation. */
    private final MerchantPaymentRequestMapper merchantPaymentRequestMapper;

    /**
     * Validates a payment request and persists it after validation succeeds.
     *
     * @param paymentRequest payment request to validate
     */
    public void paymentRequestValidate(final PaymentRequest paymentRequest) {
        // Validate the payment request with all registered validators
        paymentValidatorOrchestrator.validate(paymentRequest);
        // Persist the payment request after validation
        MerchantPaymentRequest merchantPaymentRequest =
                merchantPaymentRequestMapper.toEntity(paymentRequest);
        merchantPaymentRequestCrud.create(merchantPaymentRequest);
    }
}
