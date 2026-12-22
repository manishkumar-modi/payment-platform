package com.xcelerate.paymentvalidationservice.persistence.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;

/**
 * Stores a merchant payment request for validation and duplicate detection.
 */
@Entity
@Table(name = "merchant_payment_requests", uniqueConstraints = {
        @UniqueConstraint(name = "uk_merchant_txn_reference",
                columnNames = "merchant_txn_reference") })
@Getter
@Setter
public class MerchantPaymentRequest {

    /** Maximum stored length for end-user and transaction identifiers. */
    private static final int MAX_IDENTIFIER_LENGTH = 100;

    /** Database identifier of the persisted request. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Identifier of the end user who submitted the request. */
    @Column(name = "end_user_id", length = MAX_IDENTIFIER_LENGTH)
    private String endUserId;

    /** Merchant's unique reference for this transaction. */
    @Column(name = "merchant_txn_reference", length = MAX_IDENTIFIER_LENGTH,
            nullable = false)
    private String merchantTxnReference;

    /** Serialized payment request used for duplicate detection. */
    @Column(name = "transaction_request", columnDefinition = "TEXT")
    private String transactionRequest;

    /** Time when this record was first persisted. */
    @Column(name = "created_at", nullable = false, updatable = false,
            columnDefinition = "TIMESTAMP(2)")
    private LocalDateTime createdAt;

    /** Time when this record was last modified. */
    @Column(name = "updated_at", nullable = false,
            columnDefinition = "TIMESTAMP(2)")
    private LocalDateTime updatedAt;

    @PrePersist
    final void onCreate() {
        LocalDateTime now = LocalDateTime.now();
        createdAt = now;
        updatedAt = now;
    }

    @PreUpdate
    final void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
