package ru.aston.hometask.chain;

public class ContainsDigitCheck extends CheckHandler {

    @Override
    protected boolean performCheck(String text) {
        boolean result = text.chars().anyMatch(Character::isDigit);
        System.out.println("Проверка наличия цифры: " + result);
        return result;
    }
}
