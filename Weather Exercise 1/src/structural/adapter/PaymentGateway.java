package com.patterns.demo.structural.adapter;

public interface PaymentGateway {
    boolean pay(double amount); // amount in standard units (e.g., dollars)
}
