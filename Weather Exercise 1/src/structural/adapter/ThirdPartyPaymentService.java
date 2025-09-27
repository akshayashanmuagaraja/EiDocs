package com.patterns.demo.structural.adapter;

/**
 * Simulated 3rd-party library with an incompatible API:
 * - amounts expected in cents (int)
 * - throws RuntimeException on simulated transient failures
 */
public class ThirdPartyPaymentService {
    private int failureCounter = 0;

    public boolean makePaymentInCents(int cents) {
        // Simulate random transient failure every 3rd call
        failureCounter++;
        if (failureCounter % 3 == 0) {
            throw new RuntimeException("Transient network error to third-party gateway");
        }
        System.out.println("[ThirdParty] processed payment of " + cents + " cents");
        return true;
    }
}
