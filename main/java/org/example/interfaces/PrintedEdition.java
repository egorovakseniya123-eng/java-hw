// 1. Полиграфические издания. Возможности: оформить договор;
// открыть\редактировать\верстать издание; отправить на печать;
// отказаться от издания; оплатить издание; возобновить\закрыть издание.
// Добавить специализированные методы для Книги, Журнала, Учебного пособия.
package org.example.interfaces;

import org.example.models.EditionState;

public interface PrintedEdition {
    void signContract();
    void open();
    void edit(String text);
    void layout(String font, String alignment);
    void sendToPrint();
    void refuse();
    void pay();
    void resume();
    void close();
    EditionState getState();
}
