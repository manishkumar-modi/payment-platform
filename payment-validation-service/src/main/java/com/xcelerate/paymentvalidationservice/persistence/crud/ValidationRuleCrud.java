package com.xcelerate.paymentvalidationservice.persistence.crud;

import java.util.List;

import jakarta.persistence.EntityNotFoundException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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

	private final ValidationRuleRepository repository;

	/**
	 * Persists a new validation rule.
	 *
	 * @param rule rule to persist
	 * @return the persisted rule
	 */
	public ValidationRule create(ValidationRule rule) {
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
	 * Retrieves a validation rule by its identifier.
	 *
	 * @param id rule identifier
	 * @return the matching rule
	 * @throws EntityNotFoundException if no matching rule exists
	 */
	@Transactional(readOnly = true)
	public ValidationRule findById(Long id) {
		return repository.findById(id)
				.orElseThrow(() -> new EntityNotFoundException("Validation rule not found: " + id));
	}

	/**
	 * Updates mutable fields on an existing validation rule.
	 *
	 * @param id identifier of the rule to update
	 * @param rule rule containing the replacement values
	 * @return the updated rule
	 * @throws EntityNotFoundException if no matching rule exists
	 */
	public ValidationRule update(Long id, ValidationRule rule) {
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
	 * @throws EntityNotFoundException if no matching rule exists
	 */
	public void delete(Long id) {
		repository.delete(findById(id));
	}
}
