package ru.aston.hometask.strategy;

import java.util.Objects;

public class TextService {

    private TextFormatter formatter;

    public TextService(TextFormatter formatter) {
        this.formatter = Objects.requireNonNull(formatter, "Форматтер не должен быть null");
    }

    public void setFormatter(TextFormatter formatter) {
        this.formatter = Objects.requireNonNull(formatter, "Форматтер не должен быть null");
    }

    public String formatText(String text) {
        return formatter.format(text);
    }
}
