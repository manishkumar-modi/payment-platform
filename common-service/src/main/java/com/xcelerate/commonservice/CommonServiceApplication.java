package com.xcelerate.commonservice;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the common service application.
 */
@Slf4j
@SpringBootApplication
public final class CommonServiceApplication {

    private CommonServiceApplication() {
    }

    /**
     * Starts the common service application.
     *
     * @param args application arguments supplied by the JVM
     */
    public static void main(final String[] args) {
        SpringApplication.run(CommonServiceApplication.class, args);
    }

}
