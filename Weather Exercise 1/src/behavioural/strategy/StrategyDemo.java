package com.patterns.demo.behavioural.strategy;

public class StrategyDemo {
    public static void runDemo() {
        System.out.println("--- Strategy Pattern Demo ---");
        PaymentContext ctx = new PaymentContext(new CreditCardStrategy("4111111111111111"));
        ctx.pay(99.95);

        // Switch strategy at runtime
        ctx.setStrategy(new UPIStrategy("alice@bank")); 
        ctx.pay(12.50);
    }
}
