package com.xcelerate.paymentvalidationservice.persistence.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.xcelerate.paymentvalidationservice.persistence.entity.MerchantPaymentRequest;

/**
 * Persistence operations for merchant payment requests.
 */
public interface MerchantPaymentRequestRepository extends JpaRepository<MerchantPaymentRequest, Long> {

	Optional<MerchantPaymentRequest> findByMerchantTxnReference(String merchantTxnReference);
}
