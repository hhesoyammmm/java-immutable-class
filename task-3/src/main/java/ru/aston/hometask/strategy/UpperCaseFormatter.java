package ru.aston.hometask.strategy;

import java.util.Locale;
import java.util.Objects;

public class UpperCaseFormatter implements TextFormatter {

    @Override
    public String format(String text) {
        return Objects.requireNonNull(text, "Текст не должен быть null")
                .toUpperCase(Locale.ROOT);
    }
}
