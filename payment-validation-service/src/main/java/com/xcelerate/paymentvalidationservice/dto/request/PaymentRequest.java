package com.xcelerate.paymentvalidationservice.dto.request;

import java.math.BigDecimal;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

/**
 * Represents a payment request containing user and payment details.
 */
@Getter
@Setter
public class PaymentRequest {

	private User user;

	private Payment payment;

	/**
	 * User data included in the payment request.
	 */
	@Getter
	@Setter
	public static class User {

		private String endUserId;

		private String firstName;

		private String lastName;

		private String email;

		private String phone;

		private String country;

		private String locale;
	}

	/**
	 * Payment data included in the requested transaction.
	 */
	@Getter
	@Setter
	public static class Payment {

		private BigDecimal totalAmount;

		private String currency;

		private String type;

		private String method;

		private String provider;

		private String merchantTransactionReference;

		private String cancelUrl;

		private String successUrl;

		private String brandName;

		private List<LineItem> lineItemList;
	}

	/**
	 * Item details included in a payment.
	 */
	@Getter
	@Setter
	public static class LineItem {

		private Integer quantity;

		private String currency;

		private String productName;

		private BigDecimal unitAmount;
	}
}
