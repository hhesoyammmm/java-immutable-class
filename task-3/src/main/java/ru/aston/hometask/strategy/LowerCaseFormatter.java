package ru.aston.hometask.strategy;

import java.util.Locale;
import java.util.Objects;

public class LowerCaseFormatter implements TextFormatter {

    @Override
    public String format(String text) {
        return Objects.requireNonNull(text, "Текст не должен быть null")
                .toLowerCase(Locale.ROOT);
    }
}
