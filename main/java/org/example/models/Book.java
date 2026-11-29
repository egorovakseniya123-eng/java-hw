package org.example.models;

public class Book extends Edition {
    private String id;
    private int numOfIllustrations;

    public Book(String title) {
        super(title);
    }

    public void setId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Id пуст");
        }
        this.id = id;
    }

    public void addIllustrations(int count) {
        if (count <= 0) {
            throw new IllegalArgumentException("Количество должно быть > 0");
        }
        numOfIllustrations += count;
    }

    public String getId() {
        return id;
    }

    public int getNumOfIllustrations() {
        return numOfIllustrations;
    }
}
