package com.example.library;

import java.util.logging.ConsoleHandler;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Configures java.util.logging for the sample app.
 */
public class LoggerConfig {
    public static void configure() {
        Logger root = Logger.getLogger("");
        root.setLevel(Level.INFO);
        ConsoleHandler ch = new ConsoleHandler();
        ch.setLevel(Level.INFO);
        root.addHandler(ch);
    }
}
