package com.xcelerate.commonservice;

import static org.mockito.Mockito.mockStatic;

import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.springframework.boot.SpringApplication;

/**
 * Tests the common service application entry point.
 */
class CommonServiceApplicationTests {

    @Test
    void mainDelegatesToSpringApplication() {
        String[] args = {"--spring.main.banner-mode=off"};
        try (MockedStatic<SpringApplication> springApplication = mockStatic(SpringApplication.class)) {
            CommonServiceApplication.main(args);

            springApplication.verify(() -> SpringApplication.run(CommonServiceApplication.class, args));
        }
    }
}
