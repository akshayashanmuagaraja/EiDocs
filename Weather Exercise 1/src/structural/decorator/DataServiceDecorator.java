package com.patterns.demo.structural.decorator;

public abstract class DataServiceDecorator implements DataService {
    protected final DataService inner;

    protected DataServiceDecorator(DataService inner) {
        if (inner == null) throw new IllegalArgumentException("inner cannot be null");
        this.inner = inner;
    }
}
