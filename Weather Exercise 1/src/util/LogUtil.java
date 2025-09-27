package com.patterns.demo.util;

import java.util.logging.ConsoleHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class LogUtil {
    private static final Logger GLOBAL = Logger.getLogger("com.patterns.demo");

    static {
        // Centralized logger configuration
        ConsoleHandler ch = new ConsoleHandler();
        ch.setFormatter(new SimpleFormatter());
        GLOBAL.addHandler(ch);
        GLOBAL.setLevel(Level.INFO);
        ch.setLevel(Level.INFO);
        // Avoid default handlers duplicating output
        GLOBAL.setUseParentHandlers(false);
    }

    public static Logger getLogger(String name) {
        return Logger.getLogger(name);
    }
}
