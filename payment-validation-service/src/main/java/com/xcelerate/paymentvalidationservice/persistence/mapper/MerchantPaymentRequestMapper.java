package com.xcelerate.paymentvalidationservice.persistence.mapper;

import org.springframework.stereotype.Component;

import tools.jackson.databind.ObjectMapper;

import com.xcelerate.paymentvalidationservice.dto.request.PaymentRequest;
import com.xcelerate.paymentvalidationservice.persistence.entity.MerchantPaymentRequest;

import lombok.RequiredArgsConstructor;

/**
 * Maps payment requests to persisted merchant payment request entities.
 */
@Component
@RequiredArgsConstructor
public class MerchantPaymentRequestMapper {

    /** Serializer used to retain the original payment request. */
    private final ObjectMapper objectMapper;

    /**
     * Creates a persistence entity containing the request identity and serialized payload.
     *
     * @param paymentRequest request to map
     * @return entity representing the request
     */
    public final MerchantPaymentRequest toEntity(final PaymentRequest paymentRequest) {
        MerchantPaymentRequest merchantPaymentRequest = new MerchantPaymentRequest();
        merchantPaymentRequest.setEndUserId(paymentRequest.getUser().getEndUserId());
        merchantPaymentRequest.setMerchantTxnReference(paymentRequest.getPayment().getMerchantTransactionReference());
        merchantPaymentRequest.setTransactionRequest(objectMapper.valueToTree(paymentRequest).toString());
        return merchantPaymentRequest;
    }
}
