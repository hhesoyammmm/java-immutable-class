package ru.aston.hometask.adapter;

import java.util.Objects;

public class FahrenheitSensorAdapter implements TemperatureSensor {

    private final LegacyFahrenheitSensor oldSensor;

    public FahrenheitSensorAdapter(LegacyFahrenheitSensor oldSensor) {
        this.oldSensor = Objects.requireNonNull(oldSensor, "Старый датчик не должен быть null");
    }

    @Override
    public double getTemperatureCelsius() {
        double fahrenheit = oldSensor.getTemperatureFahrenheit();
        return (fahrenheit - 32) * 5 / 9;
    }
}
