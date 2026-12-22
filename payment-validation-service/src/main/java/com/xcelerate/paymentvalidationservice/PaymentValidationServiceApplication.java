package com.xcelerate.paymentvalidationservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;

import com.xcelerate.commonservice.exception.handler.PaymentPlatformExceptionHandler;

/**
 * Entry point for the payment validation service.
 */
@SpringBootApplication
@Import(PaymentPlatformExceptionHandler.class)
public final class PaymentValidationServiceApplication {

    private PaymentValidationServiceApplication() {
    }

    /**
     * Starts the payment validation service.
     *
     * @param args application arguments supplied by the JVM
     */
    public static void main(final String[] args) {
        SpringApplication.run(PaymentValidationServiceApplication.class, args);
    }

}
