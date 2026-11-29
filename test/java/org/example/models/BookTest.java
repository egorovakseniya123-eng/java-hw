package org.example.models;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BookTest {
    void setId() {
        Book book = new Book("Книга о ккшк Ане");
        book.setId("123-112-5678");
        assertEquals("123-112-5678", book.getId());
    }

    @Test
    void emptyIdFails() {
        assertThrows(IllegalArgumentException.class, () -> new Book("Психология от Лены Колены").setId(" "));
    }

    @Test
    void addIllustrations() {
        Book book = new Book("Матанализ в двух слогах от Ма ши");
        book.addIllustrations(10);
        book.addIllustrations(5);
        assertEquals(15, book.getNumOfIllustrations());
    }

    @Test
    void addNonPositiveIllustrations() {
        assertThrows(IllegalArgumentException.class, () -> new Book("Демидович").addIllustrations(-1));
    }

}