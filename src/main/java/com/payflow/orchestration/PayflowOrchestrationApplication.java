package com.payflow.orchestration;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.TimeZone;

@SpringBootApplication
public class PayflowOrchestrationApplication {

    public static void main(String[] args) {

        // Force JVM timezone to UTC before Spring initializes
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));

        SpringApplication.run(PayflowOrchestrationApplication.class, args);
    }
}