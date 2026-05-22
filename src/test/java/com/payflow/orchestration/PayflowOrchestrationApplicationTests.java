package com.payflow.orchestration;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.TimeZone;

@SpringBootTest
class PayflowOrchestrationApplicationTests {

    // This static block runs before EVERYTHING else in the test context
    static {
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
    }

    @Test
    void contextLoads() {
        // If this test passes, your database connected successfully!
    }
}