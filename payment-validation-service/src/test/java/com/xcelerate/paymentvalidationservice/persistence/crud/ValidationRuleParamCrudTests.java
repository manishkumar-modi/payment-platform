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
import com.xcelerate.paymentvalidationservice.persistence.entity.ValidationRuleParam;

/**
 * Tests CRUD operations for validation rule parameters.
 */
@SpringBootTest
@Transactional
class ValidationRuleParamCrudTests {

	@Autowired
	private ValidationRuleParamCrud validationRuleParamCrud;

	@Autowired
	private ValidationRuleCrud validationRuleCrud;

	@Test
	void performsValidationRuleParamCrud() {
		ValidationRule rule = new ValidationRule();
		rule.setValidatorName("PARAM_TEST_VALIDATOR");
		rule.setPriority((short) 1);
		ValidationRule createdRule = validationRuleCrud.create(rule);

		ValidationRuleParam param = new ValidationRuleParam();
		param.setValidationRule(createdRule);
		param.setParamName("threshold");
		param.setParamValue("5");
		ValidationRuleParam created = validationRuleParamCrud.create(param);
		assertNotNull(created.getId());
		assertNotNull(created.getCreatedAt());

		ValidationRuleParam update = new ValidationRuleParam();
		update.setValidationRule(createdRule);
		update.setParamName("threshold");
		update.setParamValue("8");
		assertEquals("8", validationRuleParamCrud.update(created.getId(), update).getParamValue());

		validationRuleParamCrud.delete(created.getId());
		assertThrows(EntityNotFoundException.class,
				() -> validationRuleParamCrud.findById(created.getId()));
		validationRuleCrud.delete(createdRule.getId());
	}
}
