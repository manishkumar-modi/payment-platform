package com.xcelerate.paymentvalidationservice.persistence.crud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import jakarta.persistence.EntityNotFoundException;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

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
		assertEquals(created.getId(), merchantPaymentRequestCrud.findAll().get(0).getId());
		assertEquals(created.getId(), merchantPaymentRequestCrud
				.findByMerchantTxnReference("merchant-ref-1").orElseThrow().getId());

		MerchantPaymentRequest update = new MerchantPaymentRequest();
		update.setEndUserId("user-2");
		update.setMerchantTxnReference("merchant-ref-2");
		update.setTransactionRequest("{\"amount\":20}");
		MerchantPaymentRequest updated = merchantPaymentRequestCrud.update(created.getId(), update);
		assertEquals("merchant-ref-2", updated.getMerchantTxnReference());

		merchantPaymentRequestCrud.delete(created.getId());
		assertThrows(EntityNotFoundException.class,
				() -> merchantPaymentRequestCrud.findById(created.getId()));
		assertTrue(merchantPaymentRequestCrud.findByMerchantTxnReference("merchant-ref-2").isEmpty());
	}
}
