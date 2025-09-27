package com.patterns.demo.structural.adapter;

public class AdapterDemo {
    public static void runDemo() {
        System.out.println("--- Adapter Pattern Demo ---");
        ThirdPartyPaymentService third = new ThirdPartyPaymentService();
        PaymentGateway gateway = new ThirdPartyPaymentAdapter(third);

        // will attempt multiple times if transient failures occur
        boolean ok1 = gateway.pay(10.50);
        System.out.println("Payment 1 OK: " + ok1);
        boolean ok2 = gateway.pay(5.00);
        System.out.println("Payment 2 OK: " + ok2);
        boolean ok3 = gateway.pay(2.75);
        System.out.println("Payment 3 OK: " + ok3);
    }
}
