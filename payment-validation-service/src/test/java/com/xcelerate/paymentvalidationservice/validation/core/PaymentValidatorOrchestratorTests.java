package com.xcelerate.paymentvalidationservice.validation.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import com.xcelerate.commonservice.exception.PaymentPlatformBusinessException;
import com.xcelerate.commonservice.exception.dto.ErrorDetail;
import com.xcelerate.paymentvalidationservice.dto.request.PaymentRequest;
import com.xcelerate.paymentvalidationservice.exception.BusinessExceptionCode;
import com.xcelerate.paymentvalidationservice.persistence.crud.ValidationRuleCrud;

/**
 * Tests request validation orchestration and error handling.
 */
class PaymentValidatorOrchestratorTests {

    @Test
    void completesWhenSupportedValidatorSucceeds() {
        AtomicInteger validationCount = new AtomicInteger();
        PaymentValidator<PaymentRequest> validator = paymentRequestValidator(validationCount::incrementAndGet);
        PaymentValidatorOrchestrator orchestrator = orchestrator(List.of(validator));

        orchestrator.validate(new PaymentRequest());

        assertEquals(1, validationCount.get());
    }

    @Test
    void runsSupportedValidatorsAndCollectsValidationFailures() {
        AtomicInteger validationCount = new AtomicInteger();
        PaymentValidator<PaymentRequest> firstValidator = paymentRequestValidator(() -> {
            validationCount.incrementAndGet();
            throw new PaymentPlatformBusinessException(BusinessExceptionCode.PAYMENT_DETAILS_REQUIRED);
        }, "payment");
        PaymentValidator<PaymentRequest> secondValidator = paymentRequestValidator(() -> {
            validationCount.incrementAndGet();
            throw new PaymentPlatformBusinessException(
                    BusinessExceptionCode.MERCHANT_TRANSACTION_REFERENCE_REQUIRED);
        }, "payment.merchantTransactionReference");
        PaymentValidator<String> unrelatedValidator = new PaymentValidator<>() {
            @Override
            public Class<String> getSupportedType() {
                return String.class;
            }

            @Override
            public String getRuleName() {
                return "UNRELATED_TEST_RULE";
            }

            @Override
            public String getFieldName() {
                return "request";
            }

            @Override
            public void validate(final String request) {
                throw new AssertionError("Payment validator for String must not run.");
            }
        };
        ValidationRuleCrud validationRuleCrud = Mockito.mock(ValidationRuleCrud.class);
        Mockito.when(validationRuleCrud.findActiveValidatorNames())
                .thenReturn(List.of("TEST_RULE", "UNRELATED_TEST_RULE"));
        PaymentValidatorOrchestrator orchestrator = new PaymentValidatorOrchestrator(
                List.of(firstValidator, secondValidator, unrelatedValidator), validationRuleCrud);
        orchestrator.loadActiveRules();

        PaymentPlatformBusinessException exception = assertThrows(PaymentPlatformBusinessException.class,
                () -> orchestrator.validate(new PaymentRequest()));

        assertEquals(2, validationCount.get());
        assertRequestValidationFailure(exception);
        assertEquals(List.of(
                new ErrorDetail("payment", "PVS-003", "Payment details are required."),
                new ErrorDetail("payment.merchantTransactionReference", "PVS-011",
                        "Merchant transaction reference is required.")),
                exception.getErrors());
    }

    @Test
    void rejectsNullRequestWithRequestRequiredCode() {
        PaymentValidatorOrchestrator orchestrator = orchestrator(List.of());

        PaymentPlatformBusinessException exception = assertThrows(PaymentPlatformBusinessException.class,
                () -> orchestrator.validate(null));

        assertEquals(BusinessExceptionCode.REQUEST_REQUIRED.getCode(), exception.getCode());
    }

    @Test
    void skipsSupportedValidatorWhenRuleIsInactive() {
        AtomicInteger validationCount = new AtomicInteger();
        PaymentValidator<PaymentRequest> validator = paymentRequestValidator(
                validationCount::incrementAndGet);
        ValidationRuleCrud validationRuleCrud = Mockito.mock(ValidationRuleCrud.class);
        Mockito.when(validationRuleCrud.findActiveValidatorNames()).thenReturn(List.of());
        PaymentValidatorOrchestrator orchestrator =
                new PaymentValidatorOrchestrator(List.of(validator), validationRuleCrud);
        orchestrator.loadActiveRules();

        orchestrator.validate(new PaymentRequest());

        assertEquals(0, validationCount.get());
    }

    @Test
    void loadsAndSelectsActiveValidatorsOnlyOnceForMultipleRequests() {
        AtomicInteger validationCount = new AtomicInteger();
        AtomicInteger ruleNameReadCount = new AtomicInteger();
        PaymentValidator<PaymentRequest> validator = new PaymentValidator<>() {
            @Override
            public Class<PaymentRequest> getSupportedType() {
                return PaymentRequest.class;
            }

            @Override
            public String getRuleName() {
                ruleNameReadCount.incrementAndGet();
                return "TEST_RULE";
            }

            @Override
            public String getFieldName() {
                return "request";
            }

            @Override
            public void validate(final PaymentRequest request) {
                validationCount.incrementAndGet();
            }
        };
        ValidationRuleCrud validationRuleCrud = Mockito.mock(ValidationRuleCrud.class);
        Mockito.when(validationRuleCrud.findActiveValidatorNames())
                .thenReturn(List.of("TEST_RULE"));
        PaymentValidatorOrchestrator orchestrator =
                new PaymentValidatorOrchestrator(List.of(validator), validationRuleCrud);

        orchestrator.loadActiveRules();
        int ruleNameReadsAtStartup = ruleNameReadCount.get();
        orchestrator.validate(new PaymentRequest());
        orchestrator.validate(new PaymentRequest());

        Mockito.verify(validationRuleCrud, Mockito.times(1)).findActiveValidatorNames();
        assertEquals(ruleNameReadsAtStartup, ruleNameReadCount.get());
        assertEquals(2, validationCount.get());
    }

    @Test
    void runsActiveValidatorsInDatabasePriorityOrder() {
        List<String> executionOrder = new ArrayList<>();
        PaymentValidator<PaymentRequest> first = namedPaymentRequestValidator(
                "TEST_PRIORITY_TWO", () -> executionOrder.add("second"));
        PaymentValidator<PaymentRequest> second = namedPaymentRequestValidator(
                "TEST_PRIORITY_ONE", () -> executionOrder.add("first"));
        ValidationRuleCrud validationRuleCrud = Mockito.mock(ValidationRuleCrud.class);
        Mockito.when(validationRuleCrud.findActiveValidatorNames())
                .thenReturn(List.of("TEST_PRIORITY_ONE", "TEST_PRIORITY_TWO"));
        PaymentValidatorOrchestrator orchestrator =
                new PaymentValidatorOrchestrator(List.of(first, second), validationRuleCrud);
        orchestrator.loadActiveRules();

        orchestrator.validate(new PaymentRequest());

        assertEquals(List.of("first", "second"), executionOrder);
    }

    @Test
    void returnsSingleBusinessErrorAsFieldError() {
        PaymentPlatformBusinessException validationFailure = new PaymentPlatformBusinessException(
                BusinessExceptionCode.DUPLICATE_MERCHANT_TRANSACTION_REFERENCE, "merchant-ref-1");
        PaymentValidator<PaymentRequest> validator = paymentRequestValidator(() -> {
            throw validationFailure;
        }, "payment.merchantTransactionReference");
        PaymentValidatorOrchestrator orchestrator = orchestrator(List.of(validator));

        PaymentPlatformBusinessException exception = assertThrows(PaymentPlatformBusinessException.class,
                () -> orchestrator.validate(new PaymentRequest()));

        assertRequestValidationFailure(exception);
        assertEquals(List.of(new ErrorDetail("payment.merchantTransactionReference",
                "PVS-012", "Merchant transaction reference already exists: merchant-ref-1")),
                exception.getErrors());
    }

    @Test
    void propagatesIllegalArgumentFailureFromValidator() {
        PaymentValidator<PaymentRequest> validator = paymentRequestValidator(
                () -> {
                    throw new IllegalArgumentException("Currency is invalid.");
                });
        PaymentValidatorOrchestrator orchestrator = orchestrator(List.of(validator));

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> orchestrator.validate(new PaymentRequest()));

        assertEquals("Currency is invalid.", exception.getMessage());
    }

    private void assertRequestValidationFailure(
            final PaymentPlatformBusinessException exception) {
        assertEquals(BusinessExceptionCode.REQUEST_VALIDATION_FAILED.getCode(), exception.getCode());
        assertEquals("Request validation failed for PaymentRequest.", exception.getMessage());
    }

    private PaymentValidator<PaymentRequest> paymentRequestValidator(final Runnable action) {
        return paymentRequestValidator(action, "request");
    }

    private PaymentValidator<PaymentRequest> paymentRequestValidator(
            final Runnable action, final String fieldName) {
        return new PaymentValidator<>() {
            @Override
            public Class<PaymentRequest> getSupportedType() {
                return PaymentRequest.class;
            }

            @Override
            public String getRuleName() {
                return "TEST_RULE";
            }

            @Override
            public String getFieldName() {
                return fieldName;
            }

            @Override
            public void validate(final PaymentRequest request) {
                action.run();
            }
        };
    }

    private PaymentValidator<PaymentRequest> namedPaymentRequestValidator(
            final String ruleName, final Runnable action) {
        return new PaymentValidator<>() {
            @Override
            public Class<PaymentRequest> getSupportedType() {
                return PaymentRequest.class;
            }

            @Override
            public String getRuleName() {
                return ruleName;
            }

            @Override
            public String getFieldName() {
                return "payment";
            }

            @Override
            public void validate(final PaymentRequest request) {
                action.run();
            }
        };
    }

    private PaymentValidatorOrchestrator orchestrator(
            final List<PaymentValidator<?>> validators) {
        ValidationRuleCrud validationRuleCrud = Mockito.mock(ValidationRuleCrud.class);
        Mockito.when(validationRuleCrud.findActiveValidatorNames())
                .thenReturn(List.of("TEST_RULE"));
        PaymentValidatorOrchestrator orchestrator =
                new PaymentValidatorOrchestrator(validators, validationRuleCrud);
        orchestrator.loadActiveRules();
        return orchestrator;
    }
}
