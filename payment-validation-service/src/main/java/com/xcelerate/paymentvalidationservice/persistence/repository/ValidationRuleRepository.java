package com.xcelerate.paymentvalidationservice.persistence.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.xcelerate.paymentvalidationservice.persistence.entity.ValidationRule;

/**
 * Persistence operations for validation rules.
 */
public interface ValidationRuleRepository
        extends JpaRepository<ValidationRule, Long> {

    /**
     * Finds the rule registered for a validator.
     *
     * @param validatorName name of the validator
     * @return matching rule, if present
     */
    Optional<ValidationRule> findByValidatorName(String validatorName);
}
