package com.patterns.demo.structural.decorator;

import com.patterns.demo.util.LogUtil;
import java.util.logging.Logger;

public class CachingDecorator extends DataServiceDecorator {
    private static final Logger LOGGER = LogUtil.getLogger(CachingDecorator.class.getName());
    private String cache = null;

    public CachingDecorator(DataService inner) {
        super(inner);
    }

    @Override
    public String readData() {
        if (cache != null) {
            LOGGER.info("Returning cached data");
            return cache;
        }
        String res = inner.readData();
        cache = res;
        LOGGER.info("Cached data after read, length=" + (res == null ? 0 : res.length()));
        return res;
    }

    @Override
    public void writeData(String data) {
        LOGGER.info("writeData() invalidates cache");
        cache = null;
        inner.writeData(data);
    }
}
