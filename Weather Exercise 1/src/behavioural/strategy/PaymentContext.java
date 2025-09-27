package com.patterns.demo.behavioural.strategy;

public class PaymentContext {
    private PaymentStrategy strategy;

    public PaymentContext(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(PaymentStrategy strategy) {
        if (strategy == null) throw new IllegalArgumentException("strategy cannot be null");
        this.strategy = strategy;
    }

    public boolean pay(double amount) {
        if (strategy == null) throw new IllegalStateException("No payment strategy selected");
        return strategy.pay(amount);
    }
}
