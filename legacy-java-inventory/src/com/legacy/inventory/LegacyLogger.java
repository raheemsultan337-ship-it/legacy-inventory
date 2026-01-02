
package com.legacy.inventory;

import java.io.PrintWriter;
import java.io.File;
import java.io.FileWriter;

/**
 * Minimal logger that appends to a log file. Not thread-safe.
 */
public class LegacyLogger {

    private static final String PATH = DataFolder.path("app.log");

    public static void log(String level, String msg) {
        try {
            PrintWriter pw = new PrintWriter(new FileWriter(new File(PATH), true));
            pw.println("[" + Utils.now() + "] " + level + ": " + msg);
            pw.close();
        } catch (Exception e) {
            System.err.println("Logger failed: " + e.getMessage());
        }
    }

    public static void info(String msg) { log("INFO", msg); }
    public static void error(String msg) { log("ERROR", msg); }
}
