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
        @UniqueConstraint(name = "uk_validator_name",
                columnNames = "validator_name") })
@Getter
@Setter
public class ValidationRule {

    /** Maximum number of characters in a validator name. */
    private static final int MAX_VALIDATOR_NAME_LENGTH = 50;

    /** Database identifier of the validation rule. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Name of the validator configured by this rule. */
    @Column(name = "validator_name", length = MAX_VALIDATOR_NAME_LENGTH,
            nullable = false)
    private String validatorName;

    /** Whether the validation rule is enabled. */
    @Column(name = "is_active", nullable = false)
    private Boolean active = true;

    /** Order in which this rule is considered by the validation pipeline. */
    @Column(nullable = false)
    private Short priority;

    /** Time when this rule was first persisted. */
    @Column(name = "created_at", nullable = false, updatable = false,
            columnDefinition = "TIMESTAMP(2)")
    private LocalDateTime createdAt;

    /** Time when this rule was last modified. */
    @Column(name = "updated_at", nullable = false,
            columnDefinition = "TIMESTAMP(2)")
    private LocalDateTime updatedAt;

    /** Parameters associated with this validation rule. */
    @OneToMany(mappedBy = "validationRule")
    private List<ValidationRuleParam> params = new ArrayList<>();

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
