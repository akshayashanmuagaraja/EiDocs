package com.patterns.demo.creational.factory;

public class Bike implements Vehicle {
    @Override
    public String getType() { return "Bike"; }
    @Override
    public void drive() {
        System.out.println("Riding a bike...");
    }
}
