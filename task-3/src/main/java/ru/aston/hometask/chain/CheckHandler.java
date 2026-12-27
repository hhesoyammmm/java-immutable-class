package ru.aston.hometask.chain;

public abstract class CheckHandler {

    private CheckHandler nextHandler;

    public CheckHandler setNext(CheckHandler nextHandler) {
        this.nextHandler = nextHandler;
        return nextHandler;
    }

    public boolean check(String text) {
        if (!performCheck(text)) {
            return false;
        }

        if (nextHandler == null) {
            return true;
        }

        return nextHandler.check(text);
    }

    protected abstract boolean performCheck(String text);
}
