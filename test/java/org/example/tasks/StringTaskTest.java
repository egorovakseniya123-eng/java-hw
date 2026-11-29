package org.example.tasks;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class StringTaskTest {

    @Test
    void customAddsCommasAndMakesCopies() {
        assertEquals("a, b, a, b,", StringTask.CUSTOM.process("a b", 2, 10));
    }

    @Test
    void customCutsWordsByLimit() {
        assertEquals("a, b, a,", StringTask.CUSTOM.process("a b", 2, 3));
    }

    @Test
    void customZeroCopiesOrZeroLimit() {
        assertEquals("", StringTask.CUSTOM.process("a b", 0, 5));
        assertEquals("", StringTask.CUSTOM.process("a b", 3, 0));
    }

    @Test
    void customIgnoresExtraSpacesAndBlankText() {
        assertEquals("a, b,", StringTask.CUSTOM.process("   a    b  ", 1, 5));
        assertEquals("", StringTask.CUSTOM.process("   ", 3, 5));
        assertEquals("", StringTask.CUSTOM.process("", 3, 5));
    }

    @Test
    void customRejectInvalidArgs() {
        assertThrows(IllegalArgumentException.class, () -> StringTask.CUSTOM.process(null, 1, 1));
        assertThrows(IllegalArgumentException.class, () -> StringTask.CUSTOM.process("a", -1, 1));
        assertThrows(IllegalArgumentException.class, () -> StringTask.CUSTOM.process("a", 1, -1));
    }

    @Test
    void builtInAddsCommasAndMakesCopies() {
        assertEquals("a, b, a, b,", StringTask.processBuiltIn("a b", 2, 10));
    }

    @Test
    void builtInCutsWordsByLimit() {
        assertEquals("a, b, a,", StringTask.processBuiltIn("a b", 2, 3));
    }

    @Test
    void builtInZeroCopiesOrZeroLimit() {
        assertEquals("", StringTask.processBuiltIn("a b", 0, 5));
        assertEquals("", StringTask.processBuiltIn("a b", 3, 0));
    }

    @Test
    void builtInIgnoresExtraSpacesAndBlankText() {
        assertEquals("a, b,", StringTask.processBuiltIn("   a    b  ", 1, 5));
        assertEquals("", StringTask.processBuiltIn("   ", 3, 5));
        assertEquals("", StringTask.processBuiltIn("", 3, 5));
    }

    @Test
    void builtInRejectsInvalidArguments() {
        assertThrows(IllegalArgumentException.class, () -> StringTask.processBuiltIn(null, 1, 1));
        assertThrows(IllegalArgumentException.class, () -> StringTask.processBuiltIn("a", -1, 1));
        assertThrows(IllegalArgumentException.class, () -> StringTask.processBuiltIn("a", 1, -1));
    }

    @Test
    void bothWaysSameResult() {
        String text = "a b c";
        for (int copies = 0; copies <= 4; copies++) {
            for (int limit = 0; limit <= 14; limit++) {
                assertEquals(
                        StringTask.CUSTOM.process(text, copies, limit),
                        StringTask.processBuiltIn(text, copies, limit));
            }
        }
    }
}
