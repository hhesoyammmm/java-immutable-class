package ru.aston.hometask.proxy;

import java.util.Objects;

public class RealDocument implements Document {

    private final String content;

    public RealDocument(String content) {
        this.content = Objects.requireNonNull(content, "Содержимое документа не должно быть null");
    }

    @Override
    public String read() {
        System.out.println("Документ загружен.");
        return content;
    }
}
