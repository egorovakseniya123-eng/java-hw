package org.example.tasks;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TriangleTaskTest {
    @Test
    void customPythagoreanTriples() {
        assertEquals(1.0, TriangleTask.CUSTOM.calculate(3, 4));
        assertEquals(2.0, TriangleTask.CUSTOM.calculate(5, 12));
        assertEquals(2.0, TriangleTask.CUSTOM.calculate(6, 8));
    }

    @Test
    void customIsoscelesTriangle() {
        assertEquals((2 - Math.sqrt(2)) / 2, TriangleTask.CUSTOM.calculate(1, 1));
    }

    @Test
    void customRejectInvalidArgs() {
        assertThrows(IllegalArgumentException.class, () -> TriangleTask.CUSTOM.calculate(0, 4));
        assertThrows(IllegalArgumentException.class, () -> TriangleTask.CUSTOM.calculate(3, -4));
        assertThrows(IllegalArgumentException.class, () -> TriangleTask.CUSTOM.calculate(Double.NaN, 4));
    }

    @Test
    void builtInPythagoreanTriples() {
        assertEquals(1.0, TriangleTask.BUILT_IN.applyAsDouble(3, 4));
        assertEquals(2.0, TriangleTask.BUILT_IN.applyAsDouble(5, 12));
        assertEquals(2.0, TriangleTask.BUILT_IN.applyAsDouble(6, 8));
    }

    @Test
    void builtInIsoscelesTriangle() {
        assertEquals((2 - Math.sqrt(2)) / 2, TriangleTask.BUILT_IN.applyAsDouble(1, 1));
    }

    @Test
    void builtInRejectsInvalidArgs() {
        assertThrows(IllegalArgumentException.class, () -> TriangleTask.BUILT_IN.applyAsDouble(0, 4));
        assertThrows(IllegalArgumentException.class, () -> TriangleTask.BUILT_IN.applyAsDouble(3, -4));
        assertThrows(IllegalArgumentException.class, () -> TriangleTask.BUILT_IN.applyAsDouble(Double.NaN, 4));
    }

    @Test
    void bothWaysSameResult() {
        assertEquals(TriangleTask.CUSTOM.calculate(2, 6), TriangleTask.BUILT_IN.applyAsDouble(2, 6));
    }
}
