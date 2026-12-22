package com.xcelerate.paymentvalidationservice.persistence.crud;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.xcelerate.commonservice.exception.PaymentPlatformNotFoundException;
import com.xcelerate.paymentvalidationservice.exception.NotFoundExceptionCode;
import com.xcelerate.paymentvalidationservice.persistence.entity.ValidationRuleParam;
import com.xcelerate.paymentvalidationservice.persistence.repository.ValidationRuleParamRepository;
import lombok.RequiredArgsConstructor;

/**
 * Provides transactional CRUD operations for validation rule parameters.
 */
@Service
@Transactional
@RequiredArgsConstructor
public class ValidationRuleParamCrud {

    /** Repository used to persist validation rule parameters. */
    private final ValidationRuleParamRepository repository;

    /**
     * Persists a new validation rule parameter.
     *
     * @param param parameter to persist
     * @return the persisted parameter
     */
    public ValidationRuleParam create(final ValidationRuleParam param) {
        return repository.save(param);
    }

    /**
     * Retrieves all validation rule parameters.
     *
     * @return all validation rule parameters
     */
    @Transactional(readOnly = true)
    public List<ValidationRuleParam> findAll() {
        return repository.findAll();
    }

    /**
     * Retrieves a validation rule parameter by its identifier.
     *
     * @param id parameter identifier
     * @return the matching parameter
     * @throws PaymentPlatformNotFoundException if no matching parameter exists
     */
    @Transactional(readOnly = true)
    public ValidationRuleParam findById(final Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new PaymentPlatformNotFoundException(
                        NotFoundExceptionCode.VALIDATION_RULE_PARAM_NOT_FOUND, id));
    }

    /**
     * Updates mutable fields on an existing validation rule parameter.
     *
     * @param id identifier of the parameter to update
     * @param param parameter containing the replacement values
     * @return the updated parameter
     * @throws PaymentPlatformNotFoundException if no matching parameter exists
     */
    public ValidationRuleParam update(final Long id, final ValidationRuleParam param) {
        ValidationRuleParam existing = findById(id);
        existing.setValidationRule(param.getValidationRule());
        existing.setParamName(param.getParamName());
        existing.setParamValue(param.getParamValue());
        return repository.save(existing);
    }

    /**
     * Deletes a validation rule parameter.
     *
     * @param id identifier of the parameter to delete
     * @throws PaymentPlatformNotFoundException if no matching parameter exists
     */
    public void delete(final Long id) {
        repository.delete(findById(id));
    }
}
