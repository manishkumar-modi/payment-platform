package com.xcelerate.paymentvalidationservice.validation.core;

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
			public void validate(BaseRequest request) {
			}
		};

		assertTrue(validator.supports(BaseRequest.class));
		assertTrue(validator.supports(SpecializedRequest.class));
		assertFalse(validator.supports(UnrelatedRequest.class));
		assertFalse(validator.supports(null));
	}

	private static class BaseRequest {
	}

	private static class SpecializedRequest extends BaseRequest {
	}

	private static class UnrelatedRequest {
	}
}
