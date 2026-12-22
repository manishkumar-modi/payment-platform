package com.xcelerate.paymentprocessingservice;

import static org.mockito.Mockito.mockStatic;

import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Verifies that the payment processing service application context loads.
 */
@SpringBootTest
class PaymentProcessingServiceApplicationTests {

    @Test
    void contextLoads() {
    }

    @Test
    void mainDelegatesToSpringApplication() {
        String[] args = {"--spring.main.banner-mode=off"};
        try (MockedStatic<SpringApplication> springApplication = mockStatic(SpringApplication.class)) {
            PaymentProcessingServiceApplication.main(args);

            springApplication.verify(
                    () -> SpringApplication.run(PaymentProcessingServiceApplication.class, args));
        }
    }

}
