package com.xcelerate.paymentvalidationservice.validation.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Tests type matching provided by {@link PaymentValidator}.
 */
class PaymentValidatorTests {

    @Test
    void supportsItsRequestTypeAndSubtypesOnly() {
        PaymentValidator<BaseRequest> validator = new PaymentValidator<>() {
            @Override
            public Class<BaseRequest> getSupportedType() {
                return BaseRequest.class;
            }

            @Override
            public String getFieldName() {
                return "request";
            }

            @Override
            public void validate(final BaseRequest request) {
            }
        };

        assertTrue(validator.supports(BaseRequest.class));
        assertTrue(validator.supports(SpecializedRequest.class));
        assertFalse(validator.supports(UnrelatedRequest.class));
        assertFalse(validator.supports(null));
        assertEquals("request", validator.getFieldName());
    }

    private static class BaseRequest {
    }

    private static final class SpecializedRequest extends BaseRequest {
    }

    private static final class UnrelatedRequest {
    }
}
