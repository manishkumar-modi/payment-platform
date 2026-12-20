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

	private final ObjectMapper objectMapper;

	public MerchantPaymentRequest toEntity(PaymentRequest paymentRequest) {
		MerchantPaymentRequest merchantPaymentRequest = new MerchantPaymentRequest();
		merchantPaymentRequest.setEndUserId(paymentRequest.getUser().getEndUserId());
		merchantPaymentRequest.setMerchantTxnReference(paymentRequest.getPayment().getMerchantTransactionReference());
		merchantPaymentRequest.setTransactionRequest(objectMapper.valueToTree(paymentRequest).toString());
		return merchantPaymentRequest;
	}
}
