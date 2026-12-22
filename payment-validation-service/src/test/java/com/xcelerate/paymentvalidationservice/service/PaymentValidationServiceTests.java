package com.xcelerate.paymentvalidationservice.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoInteractions;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InOrder;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import com.xcelerate.commonservice.exception.PaymentPlatformBusinessException;
import com.xcelerate.paymentvalidationservice.dto.request.PaymentRequest;
import com.xcelerate.paymentvalidationservice.exception.BusinessExceptionCode;
import com.xcelerate.paymentvalidationservice.persistence.crud.MerchantPaymentRequestCrud;
import com.xcelerate.paymentvalidationservice.persistence.entity.MerchantPaymentRequest;
import com.xcelerate.paymentvalidationservice.persistence.mapper.MerchantPaymentRequestMapper;
import com.xcelerate.paymentvalidationservice.validation.core.PaymentValidatorOrchestrator;

/**
 * Tests orchestration of payment validators supporting payment request DTOs.
 */
class PaymentValidationServiceTests {

    @Test
    void persistsPaymentRequestAfterValidationSucceeds() throws Exception {
        PaymentRequest paymentRequest = paymentRequest();
        PaymentValidatorOrchestrator orchestrator = mock(PaymentValidatorOrchestrator.class);
        MerchantPaymentRequestCrud merchantPaymentRequestCrud = mock(MerchantPaymentRequestCrud.class);
        JsonMapper jsonMapper = JsonMapper.builder().build();
        MerchantPaymentRequestMapper mapper = new MerchantPaymentRequestMapper(jsonMapper);
        PaymentValidationService service = new PaymentValidationService(
                orchestrator, merchantPaymentRequestCrud, mapper);

        service.paymentRequestValidate(paymentRequest);

        ArgumentCaptor<MerchantPaymentRequest> transactionCaptor =
                ArgumentCaptor.forClass(MerchantPaymentRequest.class);
        InOrder callOrder = inOrder(orchestrator, merchantPaymentRequestCrud);
        callOrder.verify(orchestrator).validate(paymentRequest);
        callOrder.verify(merchantPaymentRequestCrud).create(transactionCaptor.capture());
        MerchantPaymentRequest transaction = transactionCaptor.getValue();
        assertEquals("user-123", transaction.getEndUserId());
        assertEquals("merchant-ref-1", transaction.getMerchantTxnReference());
        JsonNode storedRequest = jsonMapper.readTree(transaction.getTransactionRequest());
        assertEquals("user-123", storedRequest.path("user").path("endUserId").asText());
        assertEquals("merchant-ref-1",
                storedRequest.path("payment").path("merchantTransactionReference").asText());
    }

    @Test
    void doesNotPersistPaymentRequestWhenValidationFails() {
        PaymentRequest paymentRequest = paymentRequest();
        PaymentValidatorOrchestrator orchestrator = mock(PaymentValidatorOrchestrator.class);
        MerchantPaymentRequestCrud merchantPaymentRequestCrud = mock(MerchantPaymentRequestCrud.class);
        doThrow(new PaymentPlatformBusinessException(BusinessExceptionCode.REQUEST_REQUIRED))
                .when(orchestrator).validate(paymentRequest);
        PaymentValidationService service = new PaymentValidationService(
                orchestrator, merchantPaymentRequestCrud,
                new MerchantPaymentRequestMapper(JsonMapper.builder().build()));

        assertThrows(PaymentPlatformBusinessException.class,
                () -> service.paymentRequestValidate(paymentRequest));

        verifyNoInteractions(merchantPaymentRequestCrud);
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
