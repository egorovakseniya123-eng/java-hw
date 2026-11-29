package org.example.models;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MagazineTest {
    @Test
    void setIssueNumber() {
        Magazine magazine = new Magazine("Журнал садовода Анны");
        magazine.setIssueNumber(7);
        assertEquals(7, magazine.getIssueNumber());
    }

    @Test
    void invalidIssueNumberFails() {
        assertThrows(IllegalArgumentException.class, () -> new Magazine("Журнал пасечника Елены").setIssueNumber(-1));
    }

    @Test
    void addAdvertisement() {
        Magazine magazine = new Magazine("Журнал пастуха Марии");
        magazine.addAdvertisement("Кока кола зеро");
        magazine.addAdvertisement("Жанчик");
        assertEquals(2, magazine.getAdvertisers().size());
        assertTrue(magazine.getAdvertisers().contains("Жанчик"));
    }

    @Test
    void magazineEmptyAdvertiserFails() {
        assertThrows(IllegalArgumentException.class, () -> new Magazine("Журнал миллиардера Ксении").addAdvertisement(""));
    }

}