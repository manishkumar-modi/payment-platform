package com.xcelerate.paymentvalidationservice.persistence.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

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

    /**
     * Finds active validator names ordered by execution priority.
     *
     * @return active validator names
     */
    @Query("SELECT rule.validatorName FROM ValidationRule rule "
            + "WHERE rule.active = true ORDER BY rule.priority ASC")
    List<String> findActiveValidatorNames();
}
