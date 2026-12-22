package com.xcelerate.paymentvalidationservice.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.math.BigDecimal;

import org.mockito.ArgumentCaptor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.xcelerate.paymentvalidationservice.dto.request.PaymentRequest;
import com.xcelerate.paymentvalidationservice.service.PaymentValidationService;

/**
 * Tests the HTTP endpoint for payment request validation.
 */
@WebMvcTest(PaymentValidationController.class)
class PaymentValidationControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private PaymentValidationService paymentValidationService;

    @Test
    void postsPaymentRequestToValidationService() throws Exception {
        mockMvc.perform(post("/api/paymentRequest")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                          "user": {
                            "endUserId": "user-123"
                          },
                          "payment": {
                            "totalAmount": 25.50,
                            "currency": "USD",
                            "merchantTransactionReference": "merchant-ref-1",
                            "lineItemList": [{
                              "quantity": 2,
                              "currency": "USD",
                              "productName": "Widget",
                              "unitAmount": 12.75
                            }]
                          }
                        }
                        """))
                .andExpect(status().isOk());

        ArgumentCaptor<PaymentRequest> requestCaptor = ArgumentCaptor.forClass(PaymentRequest.class);
        verify(paymentValidationService).paymentRequestValidate(requestCaptor.capture());
        PaymentRequest request = requestCaptor.getValue();
        assertEquals("user-123", request.getUser().getEndUserId());
        assertEquals(new BigDecimal("25.50"), request.getPayment().getTotalAmount());
        assertEquals("USD", request.getPayment().getCurrency());
        assertEquals("merchant-ref-1", request.getPayment().getMerchantTransactionReference());
        PaymentRequest.LineItem lineItem = request.getPayment().getLineItemList().get(0);
        assertEquals(2, lineItem.getQuantity());
        assertEquals("USD", lineItem.getCurrency());
        assertEquals("Widget", lineItem.getProductName());
        assertEquals(new BigDecimal("12.75"), lineItem.getUnitAmount());
        verifyNoMoreInteractions(paymentValidationService);
    }
}
