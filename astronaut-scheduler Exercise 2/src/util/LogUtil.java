package com.astronaut.scheduler.util;

import java.util.logging.ConsoleHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class LogUtil {
    static {
        Logger root = Logger.getLogger(""); // configure root minimally
        root.setLevel(Level.INFO);
        ConsoleHandler ch = new ConsoleHandler();
        ch.setFormatter(new SimpleFormatter());
        ch.setLevel(Level.INFO);
        root.addHandler(ch);
        root.setUseParentHandlers(false);
    }

    public static Logger getLogger(String name) {
        return Logger.getLogger(name);
    }
}
