package com.xcelerate.paymentvalidationservice.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.xcelerate.paymentvalidationservice.dto.request.PaymentRequest;
import com.xcelerate.paymentvalidationservice.service.PaymentValidationService;

import lombok.RequiredArgsConstructor;

/**
 * HTTP endpoints for validating payment requests.
 */
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class PaymentValidationController {

    /** Service that validates and persists incoming payment requests. */
    private final PaymentValidationService paymentValidationService;

    /**
     * Validates a payment request.
     *
     * @param paymentRequest payment request from the request body
     */
    @PostMapping("/paymentRequest")
    public void paymentRequestValidate(@RequestBody final PaymentRequest paymentRequest) {
        paymentValidationService.paymentRequestValidate(paymentRequest);
    }
}
