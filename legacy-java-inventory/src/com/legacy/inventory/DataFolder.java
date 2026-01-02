
package com.legacy.inventory;

import java.io.File;

/**
 * Simple helper for data folder path.
 */
public class DataFolder {
    private static final String FOLDER = "data";

    public static void ensureDataFolder() {
        File d = new File(FOLDER);
        if (!d.exists()) d.mkdirs();
    }

    public static String path(String filename) {
        return FOLDER + File.separator + filename;
    }
}
