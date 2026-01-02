
package com.legacy.inventory;

/**
 * A very small CSV util that doesn't handle all cases (legacy).
 */
public class CSVUtil {

    public static String join(String[] parts) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < parts.length; i++) {
            String p = parts[i] == null ? "" : parts[i];
            if (p.contains(",") || p.contains("\n")) {
                sb.append('"');
                sb.append(p.replace("\"","\"\""));
                sb.append('"');
            } else {
                sb.append(p);
            }
            if (i < parts.length - 1) sb.append(',');
        }
        return sb.toString();
    }

    public static String[] split(String line) {
        // naive split by comma, handle simple quoted fields
        java.util.List<String> parts = new java.util.ArrayList<>();
        StringBuilder cur = new StringBuilder();
        boolean inQuote = false;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c == '"') {
                inQuote = !inQuote;
                continue;
            }
            if (c == ',' && !inQuote) {
                parts.add(cur.toString());
                cur.setLength(0);
                continue;
            }
            cur.append(c);
        }
        parts.add(cur.toString());
        return parts.toArray(new String[0]);
    }
}
