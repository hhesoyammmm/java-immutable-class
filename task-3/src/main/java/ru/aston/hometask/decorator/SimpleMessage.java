package ru.aston.hometask.decorator;

import java.util.Objects;

public class SimpleMessage implements Message {

    private final String text;

    public SimpleMessage(String text) {
        this.text = Objects.requireNonNull(text, "Текст сообщения не должен быть null");
    }

    @Override
    public String getText() {
        return text;
    }
}
