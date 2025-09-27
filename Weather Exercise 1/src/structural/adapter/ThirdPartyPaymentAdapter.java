package com.patterns.demo.structural.adapter;

import com.patterns.demo.util.RetryUtil;
import com.patterns.demo.util.LogUtil;
import java.util.concurrent.Callable;
import java.util.logging.Logger;

public class ThirdPartyPaymentAdapter implements PaymentGateway {
    private static final Logger LOGGER = LogUtil.getLogger(ThirdPartyPaymentAdapter.class.getName());
    private final ThirdPartyPaymentService service;

    public ThirdPartyPaymentAdapter(ThirdPartyPaymentService service) {
        if (service == null) throw new IllegalArgumentException("service cannot be null");
        this.service = service;
    }

    @Override
    public boolean pay(final double amount) {
        if (amount < 0) throw new IllegalArgumentException("amount must be non-negative");
        final int cents = (int)Math.round(amount * 100);
        try {
            // Use RetryUtil for transient third-party failures
            return RetryUtil.executeWithRetry(new Callable<Boolean>() {
                @Override
                public Boolean call() throws Exception {
                    try {
                        return service.makePaymentInCents(cents);
                    } catch (RuntimeException ex) {
                        LOGGER.warning("Third party failure: " + ex.getMessage());
                        throw ex;
                    }
                }
            }, 3, 200);
        } catch (Exception ex) {
            LOGGER.severe("Payment failed after retries: " + ex.getMessage());
            return false;
        }
    }
}
