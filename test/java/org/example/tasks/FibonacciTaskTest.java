package org.example.tasks;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FibonacciTaskTest {

    private static final long[] FIBONACCI = {
            0, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 610, 6765,
            7540113804746346429L
    };

    private static final long[] NOT_FIBONACCI = {
            4, 6, 7, 9, 10, 11, 12, 100, 145, 7540113804746346430L,
            -1, -5, -8
    };

    @Test
    void customIsFibonacciNumbers() {
        for (long n : FIBONACCI) {
            assertTrue(FibonacciTask.CUSTOM.isFibonacci(n));
        }
    }

    @Test
    void customRejectsOtherNumbers() {
        for (long n : NOT_FIBONACCI) {
            assertFalse(FibonacciTask.CUSTOM.isFibonacci(n));
        }
    }

    @Test
    void builtInIsFibonacciNumbers() {
        for (long n : FIBONACCI) {
            assertTrue(FibonacciTask.BUILD_IN.test(n));
        }
    }

    @Test
    void builtInRejectsOtherNumbers() {
        for (long n : NOT_FIBONACCI) {
            assertFalse(FibonacciTask.BUILD_IN.test(n));
        }
    }

    @Test
    void bothWaysSameResult() {
        for (long n = -10; n <= 1000; n++) {
            assertEquals(FibonacciTask.CUSTOM.isFibonacci(n), FibonacciTask.BUILD_IN.test(n));
        }
    }
}
