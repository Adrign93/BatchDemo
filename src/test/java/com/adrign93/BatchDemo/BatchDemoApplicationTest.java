package com.adrign93.BatchDemo;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.boot.SpringApplication;

import static org.mockito.ArgumentMatchers.eq;

class BatchDemoApplicationTest {

    @Test
    void testMain() {
        // Mock SpringApplication
        try (var mockStaticSpringApplication = Mockito.mockStatic(SpringApplication.class)) {
            // Call the main method
            BatchDemoApplication.main(new String[]{});

            // Verify SpringApplication.run is called with BatchDemoApplication and args
            mockStaticSpringApplication.verify(() -> SpringApplication.run(eq(BatchDemoApplication.class), eq(new String[]{})));
        }
    }
}