package com.patterns.demo.creational.builder;

import java.util.HashSet;
import java.util.Set;

public class BuilderDemo {
    public static void runDemo() {
        System.out.println("--- Builder Pattern Demo ---");
        Set<String> prefs = new HashSet<>();
        prefs.add("newsletter");
        prefs.add("sms_alerts");

        UserProfile profile = new UserProfile.Builder("raja", "raja@example.com")
                .age(30)
                .address("123, Main St")
                .preferences(prefs)
                .build();

        System.out.println(profile);

        // Minimal profile
        UserProfile minimal = new UserProfile.Builder("kavitha", "kavitha@example.com").build();
        System.out.println(minimal);
    }
}
