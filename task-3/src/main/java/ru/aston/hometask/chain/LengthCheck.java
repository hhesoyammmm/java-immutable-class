package ru.aston.hometask.chain;

public class LengthCheck extends CheckHandler {

    @Override
    protected boolean performCheck(String text) {
        boolean result = text.length() >= 3;
        System.out.println("Проверка минимальной длины: " + result);
        return result;
    }
}
