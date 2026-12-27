package ru.aston.hometask.decorator;

import java.util.Objects;

public abstract class MessageDecorator implements Message {

    protected final Message message;

    protected MessageDecorator(Message message) {
        this.message = Objects.requireNonNull(message, "Сообщение не должно быть null");
    }
}
