package com.xcelerate.paymentvalidationservice.persistence.crud;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.xcelerate.commonservice.exception.PaymentPlatformNotFoundException;
import com.xcelerate.paymentvalidationservice.exception.NotFoundExceptionCode;
import com.xcelerate.paymentvalidationservice.persistence.entity.ValidationRule;
import com.xcelerate.paymentvalidationservice.persistence.repository.ValidationRuleRepository;
import lombok.RequiredArgsConstructor;

/**
 * Provides transactional CRUD operations for validation rules.
 */
@Service
@Transactional
@RequiredArgsConstructor
public class ValidationRuleCrud {

    /** Repository used to persist validation rules. */
    private final ValidationRuleRepository repository;

    /**
     * Persists a new validation rule.
     *
     * @param rule rule to persist
     * @return the persisted rule
     */
    public ValidationRule create(final ValidationRule rule) {
        return repository.save(rule);
    }

    /**
     * Retrieves all validation rules.
     *
     * @return all validation rules
     */
    @Transactional(readOnly = true)
    public List<ValidationRule> findAll() {
        return repository.findAll();
    }

    /**
     * Retrieves active validator names in execution-priority order.
     *
     * @return active validator names
     */
    @Transactional(readOnly = true)
    public List<String> findActiveValidatorNames() {
        return repository.findActiveValidatorNames();
    }

    /**
     * Retrieves a validation rule by its identifier.
     *
     * @param id rule identifier
     * @return the matching rule
     * @throws PaymentPlatformNotFoundException if no matching rule exists
     */
    @Transactional(readOnly = true)
    public ValidationRule findById(final Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new PaymentPlatformNotFoundException(
                        NotFoundExceptionCode.VALIDATION_RULE_NOT_FOUND, id));
    }

    /**
     * Updates mutable fields on an existing validation rule.
     *
     * @param id identifier of the rule to update
     * @param rule rule containing the replacement values
     * @return the updated rule
     * @throws PaymentPlatformNotFoundException if no matching rule exists
     */
    public ValidationRule update(final Long id, final ValidationRule rule) {
        ValidationRule existing = findById(id);
        existing.setValidatorName(rule.getValidatorName());
        existing.setActive(rule.getActive());
        existing.setPriority(rule.getPriority());
        return repository.save(existing);
    }

    /**
     * Deletes a validation rule.
     *
     * @param id identifier of the rule to delete
     * @throws PaymentPlatformNotFoundException if no matching rule exists
     */
    public void delete(final Long id) {
        repository.delete(findById(id));
    }
}
