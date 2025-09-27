package com.patterns.demo.util;

import java.util.concurrent.Callable;
import java.util.logging.Logger;

public class RetryUtil {
    private static final Logger LOGGER = LogUtil.getLogger(RetryUtil.class.getName());

    /**
     * Execute callable with retry on exceptions (transient errors).
     * Simple exponential backoff.
     */
    public static <T> T executeWithRetry(Callable<T> callable, int maxAttempts, long initialDelayMillis) throws Exception {
        if (callable == null) throw new IllegalArgumentException("callable cannot be null");
        if (maxAttempts < 1) throw new IllegalArgumentException("maxAttempts must be >= 1");

        long delay = initialDelayMillis;
        int attempt = 0;
        while (true) {
            attempt++;
            try {
                return callable.call();
            } catch (Exception ex) {
                LOGGER.warning("Attempt " + attempt + " failed: " + ex.getMessage());
                if (attempt >= maxAttempts) {
                    LOGGER.severe("Max attempts reached. Rethrowing.");
                    throw ex;
                }
                Thread.sleep(delay);
                delay = Math.min(delay * 2, 5000L); // cap backoff
            }
        }
    }
}
