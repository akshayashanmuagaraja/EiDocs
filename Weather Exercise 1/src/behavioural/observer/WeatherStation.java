package com.patterns.demo.behavioural.observer;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.logging.Logger;
import com.patterns.demo.util.LogUtil;

public class WeatherStation implements Subject {
    private static final Logger LOGGER = LogUtil.getLogger(WeatherStation.class.getName());
    private final List<Observer> observers = new CopyOnWriteArrayList<>();
    private float temperatureCelsius;
    private float humidityPercent;

    @Override
    public void register(Observer o) {
        if (o == null) return;
        observers.add(o);
        LOGGER.info("Observer registered: " + o.getClass().getSimpleName());
    }

    @Override
    public void unregister(Observer o) {
        observers.remove(o);
        LOGGER.info("Observer unregistered: " + o.getClass().getSimpleName());
    }

    @Override
    public void notifyObservers() {
        for (Observer o : observers) {
            try {
                o.update(temperatureCelsius, humidityPercent);
            } catch (Exception ex) {
                LOGGER.warning("Failed to notify observer " + o.getClass().getSimpleName() + ": " + ex.getMessage());
            }
        }
    }

    public void setMeasurements(float temperatureCelsius, float humidityPercent) {
        this.temperatureCelsius = temperatureCelsius;
        this.humidityPercent = humidityPercent;
        LOGGER.info("WeatherStation new measurements: temp=" + temperatureCelsius + ", humidity=" + humidityPercent);
        notifyObservers();
    }
}
