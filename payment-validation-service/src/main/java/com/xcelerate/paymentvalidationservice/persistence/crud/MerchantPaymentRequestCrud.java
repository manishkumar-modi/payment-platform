package com.xcelerate.paymentvalidationservice.persistence.crud;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.xcelerate.commonservice.exception.PaymentPlatformNotFoundException;
import com.xcelerate.paymentvalidationservice.exception.NotFoundExceptionCode;
import com.xcelerate.paymentvalidationservice.persistence.entity.MerchantPaymentRequest;
import com.xcelerate.paymentvalidationservice.persistence.repository.MerchantPaymentRequestRepository;
import lombok.RequiredArgsConstructor;

/**
 * Provides transactional operations for persisted merchant payment requests.
 */
@Service
@Transactional
@RequiredArgsConstructor
public class MerchantPaymentRequestCrud {

    /** Repository used to persist merchant payment requests. */
    private final MerchantPaymentRequestRepository repository;

    /**
     * Persists a new merchant payment request.
     *
     * @param request request to persist
     * @return the persisted request
     */
    public MerchantPaymentRequest create(final MerchantPaymentRequest request) {
        return repository.save(request);
    }

    /**
     * Retrieves all persisted merchant payment requests.
     *
     * @return all merchant payment requests
     */
    @Transactional(readOnly = true)
    public List<MerchantPaymentRequest> findAll() {
        return repository.findAll();
    }

    /**
     * Retrieves a merchant payment request by its identifier.
     *
     * @param id request identifier
     * @return the matching request
     * @throws PaymentPlatformNotFoundException if no matching request exists
     */
    @Transactional(readOnly = true)
    public MerchantPaymentRequest findById(final Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new PaymentPlatformNotFoundException(
                        NotFoundExceptionCode.MERCHANT_PAYMENT_REQUEST_NOT_FOUND, id));
    }

    /**
     * Retrieves a merchant payment request by its merchant transaction reference.
     *
     * @param merchantTxnReference merchant transaction reference
     * @return the matching request, if one exists
     */
    @Transactional(readOnly = true)
    public Optional<MerchantPaymentRequest> findByMerchantTxnReference(
            final String merchantTxnReference) {
        return repository.findByMerchantTxnReference(merchantTxnReference);
    }

    /**
     * Updates mutable fields on an existing merchant payment request.
     *
     * @param id identifier of the request to update
     * @param request request containing the replacement values
     * @return the updated request
     * @throws PaymentPlatformNotFoundException if no matching request exists
     */
    public MerchantPaymentRequest update(final Long id, final MerchantPaymentRequest request) {
        MerchantPaymentRequest existing = findById(id);
        existing.setEndUserId(request.getEndUserId());
        existing.setMerchantTxnReference(request.getMerchantTxnReference());
        existing.setTransactionRequest(request.getTransactionRequest());
        return repository.save(existing);
    }

    /**
     * Deletes a merchant payment request.
     *
     * @param id identifier of the request to delete
     * @throws PaymentPlatformNotFoundException if no matching request exists
     */
    public void delete(final Long id) {
        repository.delete(findById(id));
    }
}
