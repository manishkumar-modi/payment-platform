package com.xcelerate.paymentvalidationservice.service;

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
class ValidationRuleServiceTests {

	@Autowired
	private ValidationRuleService validationRuleService;

	@Test
	void performsValidationRuleCrud() {
		ValidationRule rule = new ValidationRule();
		rule.setValidatorName("TEST_VALIDATOR");
		rule.setPriority((short) 5);

		ValidationRule created = validationRuleService.create(rule);
		assertNotNull(created.getId());
		assertNotNull(created.getCreatedAt());

		ValidationRule update = new ValidationRule();
		update.setValidatorName("UPDATED_VALIDATOR");
		update.setActive(false);
		update.setPriority((short) 10);
		assertEquals("UPDATED_VALIDATOR",
				validationRuleService.update(created.getId(), update).getValidatorName());

		validationRuleService.delete(created.getId());
		assertThrows(EntityNotFoundException.class,
				() -> validationRuleService.findById(created.getId()));
	}
}
