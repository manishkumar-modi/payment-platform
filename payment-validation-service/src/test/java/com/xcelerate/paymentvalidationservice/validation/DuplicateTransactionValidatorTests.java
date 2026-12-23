package com.xcelerate.paymentvalidationservice.validation;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import com.xcelerate.commonservice.exception.PaymentPlatformBusinessException;
import com.xcelerate.paymentvalidationservice.dto.request.PaymentRequest;
import com.xcelerate.paymentvalidationservice.exception.BusinessExceptionCode;
import com.xcelerate.paymentvalidationservice.persistence.crud.MerchantPaymentRequestCrud;
import com.xcelerate.paymentvalidationservice.persistence.entity.MerchantPaymentRequest;

/**
 * Tests duplicate merchant transaction reference validation.
 */
class DuplicateTransactionValidatorTests {

    private final MerchantPaymentRequestCrud merchantPaymentRequestCrud =
            Mockito.mock(MerchantPaymentRequestCrud.class);

    private final DuplicateTransactionValidator validator =
            new DuplicateTransactionValidator(merchantPaymentRequestCrud);

    @Test
    void identifiesSupportedRequestTypeAndValidatedField() {
        assertEquals(PaymentRequest.class, validator.getSupportedType());
        assertEquals("DUPLICATION_TXN_RULE", validator.getRuleName());
        assertEquals("payment.merchantTransactionReference", validator.getFieldName());
    }

    @Test
    void rejectsExistingMerchantTransactionReference() {
        PaymentRequest request = paymentRequest("merchant-ref-1");
        MerchantPaymentRequest existing = new MerchantPaymentRequest();
        when(merchantPaymentRequestCrud.findByMerchantTxnReference("merchant-ref-1"))
                .thenReturn(Optional.of(existing));

        PaymentPlatformBusinessException exception = assertThrows(PaymentPlatformBusinessException.class,
                () -> validator.validate(request));

        assertEquals(BusinessExceptionCode.DUPLICATE_MERCHANT_TRANSACTION_REFERENCE.getCode(),
                exception.getCode());
        assertEquals("Merchant transaction reference already exists: merchant-ref-1",
                exception.getMessage());
        verify(merchantPaymentRequestCrud).findByMerchantTxnReference("merchant-ref-1");
    }

    @Test
    void acceptsUniqueMerchantTransactionReference() {
        PaymentRequest request = paymentRequest("merchant-ref-2");
        when(merchantPaymentRequestCrud.findByMerchantTxnReference("merchant-ref-2"))
                .thenReturn(Optional.empty());

        assertDoesNotThrow(() -> validator.validate(request));
        verify(merchantPaymentRequestCrud).findByMerchantTxnReference("merchant-ref-2");
    }

    private PaymentRequest paymentRequest(final String merchantTransactionReference) {
        PaymentRequest request = new PaymentRequest();
        PaymentRequest.Payment payment = new PaymentRequest.Payment();
        payment.setMerchantTransactionReference(merchantTransactionReference);
        request.setPayment(payment);
        return request;
    }
}
