package com.patterns.demo.behavioural.strategy;

import com.patterns.demo.util.LogUtil;
import java.util.logging.Logger;

public class CreditCardStrategy implements PaymentStrategy {
    private static final Logger LOGGER = LogUtil.getLogger(CreditCardStrategy.class.getName());
    private final String cardNumber;

    public CreditCardStrategy(String cardNumber) {
        if (cardNumber == null || cardNumber.trim().isEmpty()) throw new IllegalArgumentException("cardNumber required");
        this.cardNumber = cardNumber;
    }

    @Override
    public boolean pay(double amount) {
        LOGGER.info("Processing credit card payment: " + amount);
        // Fake processing
        System.out.printf("Paid %.2f using Credit Card ending with %s\n", amount, cardNumber.substring(Math.max(0, cardNumber.length()-4)));
        return true;
    }
}
