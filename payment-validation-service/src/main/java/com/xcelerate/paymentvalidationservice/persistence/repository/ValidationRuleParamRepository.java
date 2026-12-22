package com.xcelerate.paymentvalidationservice.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.xcelerate.paymentvalidationservice.persistence.entity.ValidationRuleParam;

/**
 * Persistence operations for validation rule parameters.
 */
public interface ValidationRuleParamRepository
        extends JpaRepository<ValidationRuleParam, Long> {
}
