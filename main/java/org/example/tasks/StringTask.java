// 11. С помощью лямбда-выражений создать метод, который на вход принимает строку,
// количество копий N, ограничение на общую длину L. Поставить запятые после каждого слова,
// сделать N копий, и если слов больше L — не выводить остальные слова
package org.example.tasks;

import org.example.interfaces.StringRepeater;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;

public class StringTask {

    public static final StringRepeater CUSTOM = (text, copies, limit) -> {
        checkArgs(text, copies, limit);
        String trimmed = text.trim(); // удаление пробелов в начале и в конце
        String[] words = trimmed.isEmpty() ? new String[0] : trimmed.split("\\s+");

        StringBuilder result = new StringBuilder();
        int count = 0;
        outer:
        for (int i = 0; i < copies; i++) {
            for (String word : words) {
                if (count == limit) {
                    break outer; // выйти из двух циклов
                }
                if (count > 0) {
                    result.append(' ');
                }
                result.append(word).append(',');
                count++;
            }
        }
        return result.toString();
    };

    private static final Function<String, List<String>> ADD_COMMAS = text -> {
        List<String> result = new ArrayList<>();
        String trimmed = text.trim();
        if (trimmed.isEmpty()) {
            return result;
        }
        for (String word : trimmed.split("\\s+")) {
            result.add(word + ",");
        }
        return result;
    };

    private static final BiFunction<List<String>, Integer, List<String>> MAKE_COPIES= (words, copies) -> {
        List<String> result = new ArrayList<>();
        for (int i = 0; i < copies; i++) {
            result.addAll(words);
        }
        return result;
    };

    private static final BiFunction<List<String>, Integer, String> LIMIT_JOIN = (words, limit) -> {
        int n = Math.min(limit, words.size());
        return String.join(" ", words.subList(0, n));
    };

    public static String processBuiltIn(String text, int copies, int limit) {
        checkArgs(text, copies, limit);

        List<String> withCommas = ADD_COMMAS.apply(text);
        List<String> allCopies = MAKE_COPIES.apply(withCommas, copies);
        return LIMIT_JOIN.apply(allCopies, limit);
    }

    private static void checkArgs(String text, int copies, int limit) {
        if (text == null) {
            throw new IllegalArgumentException("Строка должна быть не null");
        }
        if (copies < 0) {
            throw new IllegalArgumentException("Количество копий N должно быть неотрицательным");
        }
        if (limit < 0) {
            throw new IllegalArgumentException("Ограничение L должно быть неотрицательным");
        }
    }
}
