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
		@UniqueConstraint(name = "uk_merchant_txn_reference", columnNames = "merchant_txn_reference") })
@Getter
@Setter
public class MerchantPaymentRequest {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "end_user_id", length = 100)
	private String endUserId;

	@Column(name = "merchant_txn_reference", length = 100, nullable = false)
	private String merchantTxnReference;

	@Column(name = "transaction_request", columnDefinition = "TEXT")
	private String transactionRequest;

	@Column(name = "created_at", nullable = false, updatable = false, columnDefinition = "TIMESTAMP(2)")
	private LocalDateTime createdAt;

	@Column(name = "updated_at", nullable = false, columnDefinition = "TIMESTAMP(2)")
	private LocalDateTime updatedAt;

	@PrePersist
	void onCreate() {
		// Use one timestamp for both audit fields when the entity is first persisted.
		LocalDateTime now = LocalDateTime.now();
		createdAt = now;
		updatedAt = now;
	}

	@PreUpdate
	void onUpdate() {
		updatedAt = LocalDateTime.now();
	}
}
