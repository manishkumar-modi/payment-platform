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

    /** User information associated with the payment. */
    private User user;

    /** Payment details to validate. */
    private Payment payment;

    /**
     * User data included in the payment request.
     */
    @Getter
    @Setter
    public static class User {

        /** Merchant-defined identifier for the end user. */
        private String endUserId;

        /** Given name of the end user. */
        private String firstName;

        /** Family name of the end user. */
        private String lastName;

        /** Contact email address of the end user. */
        private String email;

        /** Contact phone number of the end user. */
        private String phone;

        /** Country associated with the end user. */
        private String country;

        /** Preferred locale of the end user. */
        private String locale;
    }

    /**
     * Payment data included in the requested transaction.
     */
    @Getter
    @Setter
    public static class Payment {

        /** Total amount requested for payment. */
        private BigDecimal totalAmount;

        /** ISO currency code for the payment amount. */
        private String currency;

        /** Category of the payment transaction. */
        private String type;

        /** Payment method requested for the transaction. */
        private String method;

        /** Payment provider requested for the transaction. */
        private String provider;

        /** Merchant's unique reference for this transaction. */
        private String merchantTransactionReference;

        /** URL to redirect to when the payment is cancelled. */
        private String cancelUrl;

        /** URL to redirect to when the payment succeeds. */
        private String successUrl;

        /** Brand name presented during checkout. */
        private String brandName;

        /** Products or services included in the payment. */
        private List<LineItem> lineItemList;
    }

    /**
     * Item details included in a payment.
     */
    @Getter
    @Setter
    public static class LineItem {

        /** Number of units of this item. */
        private Integer quantity;

        /** ISO currency code for the item price. */
        private String currency;

        /** Name of the product or service. */
        private String productName;

        /** Price per unit of the product or service. */
        private BigDecimal unitAmount;
    }
}
