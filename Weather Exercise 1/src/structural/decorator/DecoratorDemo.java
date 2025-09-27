package com.patterns.demo.structural.decorator;

public class DecoratorDemo {
    public static void runDemo() {
        System.out.println("--- Decorator Pattern Demo ---");
        DataService base = new BasicDataService();

        // add logging and caching
        DataService decorated = new LoggingDecorator(new CachingDecorator(base));

        decorated.writeData("Hello Patterns");
        System.out.println("First read: " + decorated.readData());
        System.out.println("Second read (should be cached): " + decorated.readData());

        decorated.writeData("New Data");
        System.out.println("After write, read: " + decorated.readData());
    }
}
