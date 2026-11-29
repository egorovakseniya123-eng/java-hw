// 21. Дан прямоугольный треугольник с катетами a и b. С помощью лямбда-выражения найти
// радиус вписанной в треугольник окружности.
package org.example.tasks;

import org.example.interfaces.InradiusCalculator;

import java.util.function.DoubleBinaryOperator;

public class TriangleTask {
    public static final InradiusCalculator CUSTOM = (a, b) -> computeInradius(a, b);

    public static final DoubleBinaryOperator BUILT_IN = (a, b) -> computeInradius(a, b);

    private static double computeInradius(double a, double b) {
        if (!(a > 0) || !(b > 0)) {
            throw new IllegalArgumentException("Катеты должны быть положительными");
        }
        double c = Math.hypot(a, b);
        return (a + b - c) / 2;
    }
}
