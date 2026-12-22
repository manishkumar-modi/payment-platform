package com.xcelerate.paymentvalidationservice.persistence.crud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.xcelerate.commonservice.exception.PaymentPlatformNotFoundException;
import com.xcelerate.paymentvalidationservice.exception.NotFoundExceptionCode;
import com.xcelerate.paymentvalidationservice.persistence.entity.MerchantPaymentRequest;

/**
 * Tests CRUD operations for merchant payment requests.
 */
@SpringBootTest
@Transactional
class MerchantPaymentRequestCrudTests {

    @Autowired
    private MerchantPaymentRequestCrud merchantPaymentRequestCrud;

    @Test
    void performsMerchantPaymentRequestCrud() {
        MerchantPaymentRequest request = new MerchantPaymentRequest();
        request.setEndUserId("user-1");
        request.setMerchantTxnReference("merchant-ref-1");
        request.setTransactionRequest("{\"amount\":10}");

        MerchantPaymentRequest created = merchantPaymentRequestCrud.create(request);
        assertNotNull(created.getId());
        assertNotNull(created.getCreatedAt());
        assertTrue(merchantPaymentRequestCrud.findAll().stream()
                .anyMatch(found -> found.getId().equals(created.getId())));
        assertEquals(created.getId(), merchantPaymentRequestCrud
                .findByMerchantTxnReference("merchant-ref-1").orElseThrow().getId());

        MerchantPaymentRequest update = new MerchantPaymentRequest();
        update.setEndUserId("user-2");
        update.setMerchantTxnReference("merchant-ref-2");
        update.setTransactionRequest("{\"amount\":20}");
        MerchantPaymentRequest updated = merchantPaymentRequestCrud.update(created.getId(), update);
        assertEquals("merchant-ref-2", updated.getMerchantTxnReference());

        merchantPaymentRequestCrud.delete(created.getId());
        PaymentPlatformNotFoundException exception = assertThrows(PaymentPlatformNotFoundException.class,
                () -> merchantPaymentRequestCrud.findById(created.getId()));
        assertEquals(NotFoundExceptionCode.MERCHANT_PAYMENT_REQUEST_NOT_FOUND.getCode(), exception.getCode());
        assertTrue(merchantPaymentRequestCrud.findByMerchantTxnReference("merchant-ref-2").isEmpty());
    }
}
