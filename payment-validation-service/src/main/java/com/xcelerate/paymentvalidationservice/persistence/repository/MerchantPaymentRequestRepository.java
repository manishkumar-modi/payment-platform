package com.xcelerate.paymentvalidationservice.persistence.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.xcelerate.paymentvalidationservice.persistence.entity.MerchantPaymentRequest;

/**
 * Persistence operations for merchant payment requests.
 */
public interface MerchantPaymentRequestRepository
        extends JpaRepository<MerchantPaymentRequest, Long> {

    /**
     * Finds a persisted request by its merchant transaction reference.
     *
     * @param merchantTxnReference merchant transaction reference to find
     * @return matching request, if present
     */
    Optional<MerchantPaymentRequest> findByMerchantTxnReference(String merchantTxnReference);
}
