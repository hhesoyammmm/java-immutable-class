package ru.aston.hometask.decorator;

public class PrefixDecorator extends MessageDecorator {

    public PrefixDecorator(Message message) {
        super(message);
    }

    @Override
    public String getText() {
        return "[ВАЖНО] " + message.getText();
    }
}
