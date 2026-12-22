package com.xcelerate.paymentvalidationservice.persistence.entity;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;

/**
 * Tests audit timestamp updates for persistence entities.
 */
class PaymentRequestEntityTests {

    @Test
    void updatesValidationRuleUpdatedAt() {
        ValidationRule rule = new ValidationRule();
        rule.setUpdatedAt(LocalDateTime.now().minusDays(1));

        rule.onUpdate();

        assertTrue(rule.getUpdatedAt().isAfter(LocalDateTime.now().minusMinutes(1)));
    }

    @Test
    void updatesValidationRuleParamUpdatedAt() {
        ValidationRuleParam param = new ValidationRuleParam();
        param.setUpdatedAt(LocalDateTime.now().minusDays(1));

        param.onUpdate();

        assertTrue(param.getUpdatedAt().isAfter(LocalDateTime.now().minusMinutes(1)));
    }

    @Test
    void updatesMerchantPaymentRequestUpdatedAt() {
        MerchantPaymentRequest request = new MerchantPaymentRequest();
        request.setUpdatedAt(LocalDateTime.now().minusDays(1));

        request.onUpdate();

        assertTrue(request.getUpdatedAt().isAfter(LocalDateTime.now().minusMinutes(1)));
    }
}
