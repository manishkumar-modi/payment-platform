package com.xcelerate.paymentvalidationservice.persistence.mapper;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import com.xcelerate.paymentvalidationservice.dto.request.PaymentRequest;
import com.xcelerate.paymentvalidationservice.persistence.entity.MerchantPaymentRequest;

class MerchantPaymentRequestMapperTests {

    private final JsonMapper jsonMapper = JsonMapper.builder().build();

    private final MerchantPaymentRequestMapper mapper =
            new MerchantPaymentRequestMapper(jsonMapper);

    @Test
    void mapsPaymentRequestToMerchantPaymentRequest() throws Exception {
        PaymentRequest request = paymentRequest();

        MerchantPaymentRequest transaction = mapper.toEntity(request);

        assertEquals("user-123", transaction.getEndUserId());
        assertEquals("merchant-ref-1", transaction.getMerchantTxnReference());
        JsonNode storedRequest = jsonMapper.readTree(transaction.getTransactionRequest());
        assertEquals("user-123", storedRequest.path("user").path("endUserId").asText());
        assertEquals("merchant-ref-1",
                storedRequest.path("payment").path("merchantTransactionReference").asText());
    }

    private PaymentRequest paymentRequest() {
        PaymentRequest request = new PaymentRequest();
        PaymentRequest.User user = new PaymentRequest.User();
        user.setEndUserId("user-123");
        request.setUser(user);
        PaymentRequest.Payment payment = new PaymentRequest.Payment();
        payment.setMerchantTransactionReference("merchant-ref-1");
        request.setPayment(payment);
        return request;
    }
}
