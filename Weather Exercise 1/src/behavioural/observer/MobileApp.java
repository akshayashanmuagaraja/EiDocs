package com.patterns.demo.behavioural.observer;

public class MobileApp implements Observer {

    private final String deviceName;

    public MobileApp(String deviceName) {
        this.deviceName = deviceName;
    }

    @Override
    public void update(float temperatureCelsius, float humidityPercent) {
        // Demonstrate a different behavior (e.g., trigger an alert if temp too high)
        System.out.printf("[MobileApp - %s] Temp: %.2f C. Humidity: %.2f%%\n", deviceName, temperatureCelsius, humidityPercent);
        if (temperatureCelsius > 40.0f) {
            System.out.println("[MobileApp] ALERT: Extreme heat detected!");
        }
    }
}
