package com.xcelerate.paymentvalidationservice.persistence.crud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.xcelerate.commonservice.exception.PaymentPlatformNotFoundException;
import com.xcelerate.paymentvalidationservice.exception.NotFoundExceptionCode;
import com.xcelerate.paymentvalidationservice.persistence.entity.ValidationRule;

/**
 * Tests CRUD operations for validation rules.
 */
@SpringBootTest
@Transactional
class ValidationRuleCrudTests {

    /** Priority assigned to the newly created test rule. */
    private static final short INITIAL_PRIORITY = Short.parseShort("5");
    /** Priority assigned when the test rule is updated. */
    private static final short UPDATED_PRIORITY = Short.parseShort("10");

    @Autowired
    private ValidationRuleCrud validationRuleCrud;

    @Test
    void performsValidationRuleCrud() {
        ValidationRule rule = new ValidationRule();
        rule.setValidatorName("TEST_VALIDATOR");
        rule.setPriority(INITIAL_PRIORITY);

        ValidationRule created = validationRuleCrud.create(rule);
        assertNotNull(created.getId());
        assertNotNull(created.getCreatedAt());
        assertTrue(validationRuleCrud.findAll().stream()
                .anyMatch(found -> found.getId().equals(created.getId())));

        ValidationRule update = new ValidationRule();
        update.setValidatorName("UPDATED_VALIDATOR");
        update.setActive(false);
        update.setPriority(UPDATED_PRIORITY);
        assertEquals("UPDATED_VALIDATOR",
                validationRuleCrud.update(created.getId(), update).getValidatorName());

        validationRuleCrud.delete(created.getId());
        PaymentPlatformNotFoundException exception = assertThrows(PaymentPlatformNotFoundException.class,
                () -> validationRuleCrud.findById(created.getId()));
        assertEquals(NotFoundExceptionCode.VALIDATION_RULE_NOT_FOUND.getCode(), exception.getCode());
    }

    @Test
    void returnsOnlyActiveRulesInPriorityOrder() {
        ValidationRule lowerPriority = new ValidationRule();
        lowerPriority.setValidatorName("TEST_ACTIVE_HIGH_PRIORITY");
        lowerPriority.setActive(true);
        lowerPriority.setPriority(Short.parseShort("1"));

        ValidationRule higherPriority = new ValidationRule();
        higherPriority.setValidatorName("TEST_ACTIVE_LOW_PRIORITY");
        higherPriority.setActive(true);
        higherPriority.setPriority(Short.parseShort("2"));

        ValidationRule inactive = new ValidationRule();
        inactive.setValidatorName("TEST_INACTIVE_RULE");
        inactive.setActive(false);
        inactive.setPriority(Short.parseShort("0"));

        ValidationRule createdLower = validationRuleCrud.create(lowerPriority);
        ValidationRule createdHigher = validationRuleCrud.create(higherPriority);
        ValidationRule createdInactive = validationRuleCrud.create(inactive);

        List<String> activeValidatorNames = validationRuleCrud.findActiveValidatorNames();
        List<String> testRules = activeValidatorNames.stream()
                .filter(name -> name.startsWith("TEST_ACTIVE"))
                .toList();
        assertEquals(List.of("TEST_ACTIVE_HIGH_PRIORITY", "TEST_ACTIVE_LOW_PRIORITY"),
                testRules);
        assertFalse(activeValidatorNames.contains(createdInactive.getValidatorName()));

        validationRuleCrud.delete(createdLower.getId());
        validationRuleCrud.delete(createdHigher.getId());
        validationRuleCrud.delete(createdInactive.getId());
    }
}
