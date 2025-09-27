package com.patterns.demo;

import com.patterns.demo.behavioural.observer.ObserverDemo;
import com.patterns.demo.behavioural.strategy.StrategyDemo;
import com.patterns.demo.creational.builder.BuilderDemo;
import com.patterns.demo.creational.factory.VehicleFactoryDemo;
import com.patterns.demo.structural.adapter.AdapterDemo;
import com.patterns.demo.structural.decorator.DecoratorDemo;
import com.patterns.demo.util.LogUtil;

import java.util.Scanner;
import java.util.logging.Logger;

public class Main {
    private static final Logger LOGGER = LogUtil.getLogger(Main.class.getName());

    public static void main(String[] args) {
        LOGGER.info("Design Patterns Demo - starting CLI");
        Scanner scanner = new Scanner(System.in);
        boolean exit = false; // controlled loop (no hard-coded infinite loop)

        while (!exit) {
            System.out.println("\n=== Design Patterns Demo Menu ===");
            System.out.println("1) Behavioral - Observer");
            System.out.println("2) Behavioral - Strategy");
            System.out.println("3) Creational - Factory Method");
            System.out.println("4) Creational - Builder");
            System.out.println("5) Structural - Adapter");
            System.out.println("6) Structural - Decorator");
            System.out.println("7) Exit");
            System.out.print("Choose 1-7: ");

            String input = scanner.nextLine().trim();
            try {
                switch (input) {
                    case "1":
                        ObserverDemo.runDemo();
                        break;
                    case "2":
                        StrategyDemo.runDemo();
                        break;
                    case "3":
                        VehicleFactoryDemo.runDemo();
                        break;
                    case "4":
                        BuilderDemo.runDemo();
                        break;
                    case "5":
                        AdapterDemo.runDemo();
                        break;
                    case "6":
                        DecoratorDemo.runDemo();
                        break;
                    case "7":
                        exit = true;
                        break;
                    default:
                        System.out.println("Invalid option. Try again.");
                }
            } catch (Exception ex) {
                LOGGER.severe("Unhandled exception in CLI: " + ex.getMessage());
                ex.printStackTrace(System.err);
            }
        }

        scanner.close();
        LOGGER.info("Design Patterns Demo - exiting");
    }
}
