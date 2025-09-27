package com.patterns.demo.creational.builder;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class UserProfile {
    private final String name;
    private final String email;
    private final Integer age;
    private final String address;
    private final String phone;
    private final Set<String> preferences;

    private UserProfile(Builder b) {
        this.name = b.name;
        this.email = b.email;
        this.age = b.age;
        this.address = b.address;
        this.phone = b.phone;
        this.preferences = b.preferences == null ? Collections.emptySet() : Collections.unmodifiableSet(new HashSet<>(b.preferences));
    }

    public static class Builder {
        private final String name;
        private final String email;
        private Integer age;
        private String address;
        private String phone;
        private Set<String> preferences;

        public Builder(String name, String email) {
            if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("name required");
            if (email == null || email.trim().isEmpty()) throw new IllegalArgumentException("email required");
            this.name = name;
            this.email = email;
        }

        public Builder age(int age) {
            if (age < 0) throw new IllegalArgumentException("age cannot be negative");
            this.age = age;
            return this;
        }

        public Builder address(String address) {
            this.address = address;
            return this;
        }

        public Builder phone(String phone) {
            this.phone = phone;
            return this;
        }

        public Builder preferences(Set<String> prefs) {
            this.preferences = prefs;
            return this;
        }

        public UserProfile build() {
            return new UserProfile(this);
        }
    }

    @Override
    public String toString() {
        return "UserProfile{name='" + name + "', email='" + email + "', age=" + age + ", address='" + address + "', phone='" + phone + "', preferences=" + preferences + "}";
    }
}
