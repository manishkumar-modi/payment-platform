package com.xcelerate.paymentvalidationservice.persistence.crud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import jakarta.persistence.EntityNotFoundException;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.xcelerate.paymentvalidationservice.persistence.entity.ValidationRule;

/**
 * Tests CRUD operations for validation rules.
 */
@SpringBootTest
@Transactional
class ValidationRuleCrudTests {

	@Autowired
	private ValidationRuleCrud validationRuleCrud;

	@Test
	void performsValidationRuleCrud() {
		ValidationRule rule = new ValidationRule();
		rule.setValidatorName("TEST_VALIDATOR");
		rule.setPriority((short) 5);

		ValidationRule created = validationRuleCrud.create(rule);
		assertNotNull(created.getId());
		assertNotNull(created.getCreatedAt());

		ValidationRule update = new ValidationRule();
		update.setValidatorName("UPDATED_VALIDATOR");
		update.setActive(false);
		update.setPriority((short) 10);
		assertEquals("UPDATED_VALIDATOR",
				validationRuleCrud.update(created.getId(), update).getValidatorName());

		validationRuleCrud.delete(created.getId());
		assertThrows(EntityNotFoundException.class,
				() -> validationRuleCrud.findById(created.getId()));
	}
}
