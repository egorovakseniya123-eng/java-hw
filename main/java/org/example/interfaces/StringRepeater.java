package org.example.interfaces;

@FunctionalInterface
public interface StringRepeater {
    String process(String text, int copies, int limit);
}
