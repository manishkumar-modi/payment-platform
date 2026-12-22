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

    /** Maximum number of characters in a parameter name or value. */
    private static final int MAX_PARAMETER_LENGTH = 200;

    /** Database identifier of the parameter. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Rule that owns this parameter. */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "validation_rule_id", nullable = false)
    private ValidationRule validationRule;

    /** Name of this configurable parameter. */
    @Column(name = "param_name", length = MAX_PARAMETER_LENGTH,
            nullable = false)
    private String paramName;

    /** Value assigned to this configurable parameter. */
    @Column(name = "param_value", length = MAX_PARAMETER_LENGTH,
            nullable = false)
    private String paramValue;

    /** Time when this parameter was first persisted. */
    @Column(name = "created_at", nullable = false, updatable = false,
            columnDefinition = "TIMESTAMP(2)")
    private LocalDateTime createdAt;

    /** Time when this parameter was last modified. */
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
