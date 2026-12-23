package com.xcelerate.paymentvalidationservice.validation;

import org.springframework.stereotype.Component;

import com.xcelerate.commonservice.exception.PaymentPlatformBusinessException;
import com.xcelerate.paymentvalidationservice.dto.request.PaymentRequest;
import com.xcelerate.paymentvalidationservice.exception.BusinessExceptionCode;
import com.xcelerate.paymentvalidationservice.persistence.crud.MerchantPaymentRequestCrud;
import com.xcelerate.paymentvalidationservice.validation.core.PaymentValidator;

import lombok.RequiredArgsConstructor;

/**
 * Rejects payment requests that reuse an existing merchant transaction reference.
 */
@Component
@RequiredArgsConstructor
public class DuplicateTransactionValidator implements PaymentValidator<PaymentRequest> {

    /** CRUD operations used to detect previously submitted references. */
    private final MerchantPaymentRequestCrud merchantPaymentRequestCrud;

    /**
     * Returns the database validation rule name for this validator.
     *
     * @return database validation rule name
     */
    @Override
    public String getRuleName() {
        return "DUPLICATION_TXN_RULE";
    }

    /**
     * Returns the payment request type handled by this validator.
     *
     * @return {@link PaymentRequest}
     */
    @Override
    public Class<PaymentRequest> getSupportedType() {
        return PaymentRequest.class;
    }

    /**
     * Returns the path of the transaction reference checked for duplicates.
     *
     * @return the merchant transaction reference field path
     */
    @Override
    public String getFieldName() {
        return "payment.merchantTransactionReference";
    }

    /**
     * Rejects requests that reuse a previously used transaction reference.
     *
     * @param paymentRequest payment request to validate
     * @throws PaymentPlatformBusinessException if the transaction reference already exists
     */
    @Override
    public void validate(final PaymentRequest paymentRequest) {
        String transactionReference =
                paymentRequest.getPayment().getMerchantTransactionReference();
        if (merchantPaymentRequestCrud.findByMerchantTxnReference(transactionReference)
                .isPresent()) {
            throw new PaymentPlatformBusinessException(
                    BusinessExceptionCode.DUPLICATE_MERCHANT_TRANSACTION_REFERENCE,
                    transactionReference);
        }
    }
}
