package com.patterns.demo.creational.factory;

public class VehicleFactoryDemo {
    public static void runDemo() {
        System.out.println("--- Factory Method Pattern Demo ---");
        VehicleFactory carFactory = new CarFactory();
        Vehicle car = carFactory.orderVehicle();
        car.drive();

        VehicleFactory bikeFactory = new BikeFactory();
        Vehicle bike = bikeFactory.orderVehicle();
        bike.drive();
    }
}
