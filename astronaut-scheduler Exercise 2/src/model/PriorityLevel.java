package com.astronaut.scheduler.model;

public enum PriorityLevel {
    HIGH, MEDIUM, LOW;

    public static PriorityLevel fromString(String s) {
        if (s == null) throw new IllegalArgumentException("Priority cannot be null");
        try {
            return PriorityLevel.valueOf(s.trim().toUpperCase());
        } catch (Exception ex) {
            throw new IllegalArgumentException("Invalid priority. Use HIGH, MEDIUM, or LOW");
        }
    }
}
