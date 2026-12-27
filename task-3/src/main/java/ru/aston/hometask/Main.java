package ru.aston.hometask;

import ru.aston.hometask.adapter.FahrenheitSensorAdapter;
import ru.aston.hometask.adapter.LegacyFahrenheitSensor;
import ru.aston.hometask.adapter.TemperatureSensor;
import ru.aston.hometask.builder.Computer;
import ru.aston.hometask.chain.CheckHandler;
import ru.aston.hometask.chain.ContainsDigitCheck;
import ru.aston.hometask.chain.LengthCheck;
import ru.aston.hometask.chain.NotEmptyCheck;
import ru.aston.hometask.decorator.Message;
import ru.aston.hometask.decorator.PrefixDecorator;
import ru.aston.hometask.decorator.SignatureDecorator;
import ru.aston.hometask.decorator.SimpleMessage;
import ru.aston.hometask.proxy.Document;
import ru.aston.hometask.proxy.DocumentProxy;
import ru.aston.hometask.strategy.LowerCaseFormatter;
import ru.aston.hometask.strategy.TextService;
import ru.aston.hometask.strategy.UpperCaseFormatter;

public class Main {

    public static void main(String[] args) {
        demonstrateStrategy();
        demonstrateChain();
        demonstrateBuilder();
        demonstrateProxy();
        demonstrateDecorator();
        demonstrateAdapter();
    }

    private static void demonstrateStrategy() {
        System.out.println("\n1. ПАТТЕРН STRATEGY");

        TextService textService = new TextService(new UpperCaseFormatter());
        System.out.println("Верхний регистр: " + textService.formatText("Привет, Java!"));

        textService.setFormatter(new LowerCaseFormatter());
        System.out.println("Нижний регистр: " + textService.formatText("Привет, Java!"));
    }

    private static void demonstrateChain() {
        System.out.println("\n2. ПАТТЕРН CHAIN OF RESPONSIBILITY");

        CheckHandler firstCheck = new NotEmptyCheck();
        CheckHandler secondCheck = new LengthCheck();
        CheckHandler thirdCheck = new ContainsDigitCheck();

        firstCheck.setNext(secondCheck).setNext(thirdCheck);

        String text = "Java21";
        boolean result = firstCheck.check(text);
        System.out.println("Результат проверки: " + result);
    }

    private static void demonstrateBuilder() {
        System.out.println("\n3. ПАТТЕРН BUILDER");

        Computer computer = new Computer.Builder()
                .processor("Intel Core i5")
                .memoryGb(16)
                .storageGb(512)
                .build();

        System.out.println(computer);
    }

    private static void demonstrateProxy() {
        System.out.println("\n4. ПАТТЕРН PROXY");

        Document allowedDocument = new DocumentProxy("Секретный текст документа.", true);
        Document deniedDocument = new DocumentProxy("Секретный текст документа.", false);

        System.out.println("С доступом: " + allowedDocument.read());
        System.out.println("Без доступа: " + deniedDocument.read());
    }

    private static void demonstrateDecorator() {
        System.out.println("\n5. ПАТТЕРН DECORATOR");

        Message message = new SimpleMessage("Операция выполнена.");
        message = new PrefixDecorator(message);
        message = new SignatureDecorator(message);

        System.out.println(message.getText());
    }

    private static void demonstrateAdapter() {
        System.out.println("\n6. ПАТТЕРН ADAPTER");

        LegacyFahrenheitSensor oldSensor = new LegacyFahrenheitSensor();
        TemperatureSensor sensor = new FahrenheitSensorAdapter(oldSensor);

        System.out.printf("Температура по Цельсию: %.1f °C%n", sensor.getTemperatureCelsius());
    }
}
