package com.patterns.demo.behavioural.observer;

public class ObserverDemo {
    public static void runDemo() throws InterruptedException {
        System.out.println("--- Observer Pattern Demo ---");
        WeatherStation station = new WeatherStation();
        DisplayUnit display = new DisplayUnit();
        MobileApp mobile = new MobileApp("AlicePhone");

        station.register(display);
        station.register(mobile);

        station.setMeasurements(25.0f, 55.0f);
        Thread.sleep(200);
        station.setMeasurements(42.5f, 35.0f); // will trigger mobile alert
        station.unregister(display);
        Thread.sleep(200);
        station.setMeasurements(22.3f, 70.0f);
    }
}
