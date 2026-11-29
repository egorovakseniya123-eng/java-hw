package org.example.models;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TextbookTest {
    @Test
    void setGrade() {
        Textbook textbook = new Textbook("Учебное пособие для самых маленьких");
        textbook.setGrade("4 курс");
        assertEquals("4 курс", textbook.getGrade());
    }

    @Test
    void setEmptyGrade() {
        assertThrows(IllegalArgumentException.class, () -> new Textbook("Дифуры для дошкольников").setGrade(null));
    }

    @Test
    void addExercises() {
        Textbook textbook = new Textbook("Изучение Godot для стариков");
        textbook.addExercises(100);
        textbook.addExercises(50);
        assertEquals(150, textbook.getExercises());
    }

    @Test
    void addNonPositiveExercisesFail() {
        assertThrows(IllegalArgumentException.class, () -> new Textbook("Для чего добавлять лавровый лист").addExercises(-5));
    }
}