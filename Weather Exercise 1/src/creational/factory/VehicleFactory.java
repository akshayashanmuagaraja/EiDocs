package com.patterns.demo.creational.factory;

public abstract class VehicleFactory {
    // Factory Method
    protected abstract Vehicle createVehicle();

    // Template method that uses factory method
    public Vehicle orderVehicle() {
        Vehicle v = createVehicle();
        // potential common processing
        System.out.println("Order placed for: " + v.getType());
        return v;
    }
}
