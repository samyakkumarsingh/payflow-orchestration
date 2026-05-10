package com.payflow.orchestration;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.TimeZone;

@SpringBootApplication
public class PayflowOrchestrationApplication {

    public static void main(String[] args) {
        // Enforce strict UTC timezone BEFORE Spring Boot or the database pool initializes
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
        
        SpringApplication.run(PayflowOrchestrationApplication.class, args);
    }
}