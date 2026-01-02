
package com.legacy.inventory;

import java.io.PrintWriter;
import java.io.File;
import java.util.List;

/**
 * Exports products to a CSV path.
 */
public class Exporter {

    public static boolean exportProducts(String csvPath) {
        try {
            PrintWriter pw = new PrintWriter(new File(csvPath));
            List<Product> products = LegacyRepository.getInstance().getAllProducts();
            for (Product p : products) {
                pw.println(CSVUtil.join(new String[] { p.getSku(), p.getName(), Integer.toString(p.getQuantity()), Double.toString(p.getPrice()) }));
            }
            pw.close();
            return true;
        } catch (Exception e) {
            System.err.println("Export failed: " + e.getMessage());
            return false;
        }
    }
}
