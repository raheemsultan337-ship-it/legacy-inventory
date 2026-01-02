
package com.legacy.inventory;

import java.text.DecimalFormat;
import java.util.Date;
import java.text.SimpleDateFormat;

/**
 * Misc helpers used around the legacy codebase.
 */
public class Utils {

    public static String fmtMoney(double d) {
        DecimalFormat fmt = new DecimalFormat("0.00");
        return fmt.format(d);
    }

    public static String now() {
        SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return fmt.format(new Date());
    }

    // Legacy conversion util - duplicates other functionality
    public static int parseInt(String s, int fallback) {
        try {
            return Integer.parseInt(s);
        } catch (Exception e) {
            return fallback;
        }
    }
}
