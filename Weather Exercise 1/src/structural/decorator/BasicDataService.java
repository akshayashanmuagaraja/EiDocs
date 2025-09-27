package com.patterns.demo.structural.decorator;

public class BasicDataService implements DataService {
    private String storage = "";

    @Override
    public String readData() {
        return storage;
    }

    @Override
    public void writeData(String data) {
        this.storage = data;
    }
}
