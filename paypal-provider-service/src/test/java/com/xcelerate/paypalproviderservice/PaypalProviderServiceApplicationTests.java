package com.xcelerate.paypalproviderservice;

import static org.mockito.Mockito.mockStatic;

import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Verifies that the PayPal provider service application context loads.
 */
@SpringBootTest
class PaypalProviderServiceApplicationTests {

    @Test
    void contextLoads() {
    }

    @Test
    void mainDelegatesToSpringApplication() {
        String[] args = {"--spring.main.banner-mode=off"};
        try (MockedStatic<SpringApplication> springApplication = mockStatic(SpringApplication.class)) {
            PaypalProviderServiceApplication.main(args);

            springApplication.verify(() -> SpringApplication.run(PaypalProviderServiceApplication.class, args));
        }
    }

}
