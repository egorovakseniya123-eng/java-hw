package org.example.interfaces;

import org.example.models.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EditionTest {
    private Book edition;

    @BeforeEach
    void setUp() {
        edition = new Book("Красавица Лена и страшила матанализ");
    }

    @Test
    void newEditionHasNewState() {
        assertEquals(EditionState.NEW, edition.getState());
    }

    @Test
    void emptyTitleIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Book(" "));
    }

    @Test
    void signContract() {
        edition.signContract();
        assertEquals(EditionState.CONTRACT_SIGNED, edition.getState());
    }

    @Test
    void signContractTwice() {
        edition.signContract();
        assertThrows(IllegalStateException.class, () -> edition.signContract());
    }

    @Test
    void openContent() {
        assertThrows(IllegalStateException.class, () -> edition.open());
        edition.signContract();
        edition.open();
        assertEquals(EditionState.OPEN, edition.getState());
    }

    @Test
    void editContent() {
        edition.signContract();
        edition.open();
        edition.edit("Великий принц Аня Шаурмечная победила дракона Марию");
        assertEquals(EditionState.EDITING, edition.getState());
        assertTrue(edition.getContent().contains("Великий принц Аня Шаурмечная победила дракона Марию"));
    }

    @Test
    void editWithEmptyText() {
        edition.signContract();
        edition.open();
        assertThrows(IllegalArgumentException.class, () -> edition.edit(null));
        assertThrows(IllegalArgumentException.class, () -> edition.edit(""));
    }

    @Test
    void editBeforeOpen() {
        assertThrows(IllegalStateException.class, () -> edition.edit("Но Лена любила только его одного - матан"));
    }

    @Test
    void layoutRequiresEditing() {
        edition.signContract();
        edition.open();
        assertThrows(IllegalStateException.class, () -> edition.layout("Arial", "left"));
        edition.edit("А он, в свою очередь, души не чаял в драконе Марии");
        edition.layout("Arial", "left");
        assertEquals(EditionState.LAYOUT_DONE, edition.getState());
    }

    @Test
    void editAfterLayout() {
        edition.signContract();
        edition.open();
        edition.edit("Но принц Аня не могла смирится с этим");
        edition.layout("Arial", "left");
        edition.edit("И попросила руки и сердца у Гайыпова");
        assertEquals(EditionState.EDITING, edition.getState());
    }

    @Test
    void payContent() {
        edition.signContract();
        edition.pay();
        assertTrue(edition.isPaid());
    }

    @Test
    void payBeforeContract() {
        assertThrows(IllegalStateException.class, () -> edition.pay());
    }

    @Test
    void payTwice() {
        edition.signContract();
        edition.pay();
        assertThrows(IllegalStateException.class, () -> edition.pay());
    }

    @Test
    void sendToPrintWithoutPayment() {
        edition.signContract();
        edition.open();
        edition.edit("А он спросил у нее: Сырная или гавайская?");
        edition.layout("Arial", "left");
        assertThrows(IllegalStateException.class, () -> edition.sendToPrint());
    }

    @Test
    void sendToPrintWithoutLayout() {
        edition.signContract();
        edition.pay();
        assertThrows(IllegalStateException.class, () -> edition.sendToPrint());
    }

    @Test
    void refuseContent() {
        edition.signContract();
        edition.refuse();
        assertEquals(EditionState.REFUSED, edition.getState());
    }

    @Test
    void refuseNewEdition() {
        edition.refuse();
        assertEquals(EditionState.REFUSED, edition.getState());
    }

    @Test
    void refuseAfterPrint() {
        edition.signContract();
        edition.open();
        edition.edit("И это разбило ей сердце, ведь она хотела Арабскую");
        edition.layout("Arial", "left");
        edition.pay();
        edition.sendToPrint();
        assertThrows(IllegalStateException.class, () -> edition.refuse());
    }

    @Test
    void payAfterRefuse() {
        edition.signContract();
        edition.refuse();
        assertThrows(IllegalStateException.class, () -> edition.pay());
    }

    @Test
    void resumeRestoresPreviousState() {
        edition.signContract();
        edition.open();
        edition.refuse();
        edition.resume();
        assertEquals(EditionState.OPEN, edition.getState());
    }

    @Test
    void resumeWithoutRefuse() {
        edition.signContract();
        assertThrows(IllegalStateException.class, () -> edition.resume());
    }

    @Test
    void closeAfterPrint() {
        edition.signContract();
        edition.open();
        edition.edit("Ох уж этот любовный пятиугольник");
        edition.layout("Arial", "left");
        edition.pay();
        edition.sendToPrint();
        edition.close();
        assertEquals(EditionState.CLOSED, edition.getState());
    }

    @Test
    void closeAfterRefuse() {
        edition.signContract();
        edition.refuse();
        edition.close();
        assertEquals(EditionState.CLOSED, edition.getState());
    }

    @Test
    void closeInWorkFails() {
        edition.signContract();
        assertThrows(IllegalStateException.class, () -> edition.close());
    }
}