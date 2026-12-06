package com.xcelerate.paymentvalidationservice.persistence.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/**
 * A parameter value belonging to a validation rule.
 */
@Entity
@Table(name = "validation_rule_params")
@Getter
@Setter
public class ValidationRuleParam {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "validation_rule_id", nullable = false)
	private ValidationRule validationRule;

	@Column(name = "param_name", length = 200, nullable = false)
	private String paramName;

	@Column(name = "param_value", length = 200, nullable = false)
	private String paramValue;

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
