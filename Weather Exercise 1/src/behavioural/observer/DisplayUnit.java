package com.patterns.demo.behavioural.observer;

public class DisplayUnit implements Observer {

    @Override
    public void update(float temperatureCelsius, float humidityPercent) {
        System.out.printf("[DisplayUnit] Current Temp: %.2f C, Humidity: %.2f%%\n", temperatureCelsius, humidityPercent);
    }
}
