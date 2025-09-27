package com.patterns.demo.structural.decorator;

import com.patterns.demo.util.LogUtil;
import java.util.logging.Logger;

public class LoggingDecorator extends DataServiceDecorator {
    private static final Logger LOGGER = LogUtil.getLogger(LoggingDecorator.class.getName());

    public LoggingDecorator(DataService inner) {
        super(inner);
    }

    @Override
    public String readData() {
        LOGGER.info("readData() called");
        String res = inner.readData();
        LOGGER.info("readData() returned length=" + (res == null ? 0 : res.length()));
        return res;
    }

    @Override
    public void writeData(String data) {
        LOGGER.info("writeData() called with length=" + (data == null ? 0 : data.length()));
        inner.writeData(data);
    }
}
