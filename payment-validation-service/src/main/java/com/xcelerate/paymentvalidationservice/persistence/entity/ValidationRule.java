package com.xcelerate.paymentvalidationservice.persistence.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;

/**
 * A configurable validation rule that may have rule-specific parameters.
 */
@Entity
@Table(name = "validation_rules", uniqueConstraints = {
		@UniqueConstraint(name = "uk_validator_name", columnNames = "validator_name") })
@Getter
@Setter
public class ValidationRule {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "validator_name", length = 50, nullable = false)
	private String validatorName;

	@Column(name = "is_active", nullable = false)
	private Boolean active = true;

	@Column(nullable = false)
	private Short priority;

	@Column(name = "created_at", nullable = false, updatable = false, columnDefinition = "TIMESTAMP(2)")
	private LocalDateTime createdAt;

	@Column(name = "updated_at", nullable = false, columnDefinition = "TIMESTAMP(2)")
	private LocalDateTime updatedAt;

	@OneToMany(mappedBy = "validationRule")
	private List<ValidationRuleParam> params = new ArrayList<>();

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
