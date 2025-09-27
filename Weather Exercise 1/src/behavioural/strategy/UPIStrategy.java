package com.patterns.demo.behavioural.strategy;

import com.patterns.demo.util.LogUtil;
import java.util.logging.Logger;

public class UPIStrategy implements PaymentStrategy {
    private static final Logger LOGGER = LogUtil.getLogger(UPIStrategy.class.getName());
    private final String upiId;

    public UPIStrategy(String upiId) {
        if (upiId == null || upiId.trim().isEmpty()) throw new IllegalArgumentException("UPI ID required");
        this.upiId = upiId;
    }

    @Override
    public boolean pay(double amount) {
        LOGGER.info("Processing UPI payment: " + amount);
        System.out.printf("Paid %.2f using UPI id %s\n", amount, upiId);
        return true;
    }
}
