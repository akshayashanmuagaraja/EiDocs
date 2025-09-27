package com.astronaut.scheduler;

import com.astronaut.scheduler.cli.Menu;
import com.astronaut.scheduler.util.LogUtil;

import java.util.logging.Logger;

public class Main {
    private static final Logger LOGGER = LogUtil.getLogger(Main.class.getName());
    public static void main(String[] args) {
        LOGGER.info("Astronaut Scheduler starting");
        try {
            Menu menu = new Menu();
            menu.run();
        } catch (Exception ex) {
            LOGGER.severe("Fatal error: " + ex.getMessage());
            ex.printStackTrace(System.err);
        } finally {
            LOGGER.info("Astronaut Scheduler exiting");
        }
    }
}
