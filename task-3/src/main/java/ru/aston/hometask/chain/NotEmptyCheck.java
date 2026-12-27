package ru.aston.hometask.chain;

public class NotEmptyCheck extends CheckHandler {

    @Override
    protected boolean performCheck(String text) {
        boolean result = text != null && !text.isBlank();
        System.out.println("Проверка на пустой текст: " + result);
        return result;
    }
}
