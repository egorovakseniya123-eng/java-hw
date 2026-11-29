package org.example.models;

import org.example.interfaces.PrintedEdition;

import java.util.Arrays;

public abstract class Edition implements PrintedEdition {
    private final String title;
    private EditionState state = EditionState.NEW;
    private EditionState stateBeforeRefuse; // чтобы восстановить работу с определенного места
    private final StringBuilder content = new StringBuilder();
    private boolean paid;
    private String font;
    private String alignment;

    public Edition(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Название не может быть пустым");
        }
        this.title = title;
    }

    @Override
    public void signContract() {
        check(EditionState.NEW);
        state = EditionState.CONTRACT_SIGNED;
    }

    @Override
    public void open() {
        check(EditionState.CONTRACT_SIGNED);
        state = EditionState.OPEN;
    }

    @Override
    public void edit(String text) {
        check(EditionState.OPEN, EditionState.EDITING, EditionState.LAYOUT_DONE);
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException("Правка пуста");
        }
        content.append(text);
        state = EditionState.EDITING;
    }

    @Override
    public void layout(String font, String alignment) {
        check(EditionState.EDITING);
        if (font == null || font.isBlank()) {
            throw new IllegalArgumentException("Шрифт не указан");
        }
        this.font = font;
        if (alignment == null || alignment.isBlank()) {
            throw new IllegalArgumentException("Выравнивание не указан");
        }
        this.alignment = alignment;
        state = EditionState.LAYOUT_DONE;
    }

    @Override
    public void pay() {
        check(EditionState.CONTRACT_SIGNED, EditionState.OPEN, EditionState.EDITING, EditionState.LAYOUT_DONE);
        if (paid) {
            throw new IllegalStateException("Издание уже оплачено");
        }
        paid = true;
    }

    @Override
    public void sendToPrint() {
        check(EditionState.LAYOUT_DONE);
        if (!paid) {
            throw new IllegalStateException("Издание не оплачено");
        }
        state = EditionState.PRINTING;
    }

    @Override
    public void refuse() {
        check(EditionState.NEW, EditionState.CONTRACT_SIGNED, EditionState.OPEN, EditionState.EDITING, EditionState.LAYOUT_DONE);
        stateBeforeRefuse = state;
        state = EditionState.REFUSED;
    }

    @Override
    public void resume() {
        check(EditionState.REFUSED);
        state = stateBeforeRefuse;
    }

    @Override
    public void close() {
        check(EditionState.PRINTING, EditionState.REFUSED);
        state = EditionState.CLOSED;
    }

    @Override
    public EditionState getState() {
        return state;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content.toString();
    }

    public boolean isPaid() {
        return paid;
    }

    public String getFont() {
        return font;
    }

    public String getAlignment() {
        return alignment;
    }

    protected void check(EditionState... allowed) { // EditionState[]
        if (!Arrays.asList(allowed).contains(state)) {
            throw new IllegalStateException("Операция недоступна в состоянии " + state + ", допустимо: " + Arrays.toString(allowed));
        }
    }
}
