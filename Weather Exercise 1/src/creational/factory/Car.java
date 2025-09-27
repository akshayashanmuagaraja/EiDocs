package com.patterns.demo.creational.factory;

public class Car implements Vehicle {
    @Override
    public String getType() { return "Car"; }
    @Override
    public void drive() {
        System.out.println("Driving a car...");
    }
}
