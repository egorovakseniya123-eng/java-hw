//5. Определить, является ли число элементом Фибоначчи с помощью лямбда выражений.
package org.example.tasks;

import org.example.interfaces.FibonacciChecker;

import java.util.function.Predicate;

public class FibonacciTask {
    private static boolean isFibonacci(long n) {
        if (n < 0) {
            return false;
        }
        long a = 0;
        long b = 1;
        while (a < n && b > 0) {
            long next = a + b;
            a = b;
            b = next;
        }
        return a == n;
    }

    public static final FibonacciChecker CUSTOM = number -> isFibonacci(number);

    public static final Predicate<Long> BUILD_IN = number -> isFibonacci(number);
}
