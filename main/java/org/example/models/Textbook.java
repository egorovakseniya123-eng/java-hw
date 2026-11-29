package org.example.models;

public class Textbook extends Edition {
    private String grade;
    private int exercises;

    public Textbook(String title) {
        super(title);
    }

    public void setGrade(String grade) {
        if (grade == null || grade.isBlank()) {
            throw new IllegalArgumentException("Не указан класс/курс");
        }
        this.grade = grade;
    }

    public void addExercises(int count) {
        if (count <= 0) {
            throw new IllegalArgumentException("Количество должно быть > 0");
        }
        exercises += count;
    }

    public String getGrade() {
        return grade;
    }

    public int getExercises() {
        return exercises;
    }
}
