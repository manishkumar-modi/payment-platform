package com.xcelerate.paymentvalidationservice.persistence.crud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
}
