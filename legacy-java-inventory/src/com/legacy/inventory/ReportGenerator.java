
package com.legacy.inventory;

import java.io.PrintWriter;
import java.io.File;
import java.util.List;

/**
 * Spin up a plain text report summarizing inventory and sales.
 * This code writes files directly and formats manually.
 */
public class ReportGenerator {

    public static void generateSummary(LegacyRepository repo) {
        try {
            File f = new File(DataFolder.path("report.txt"));
            PrintWriter pw = new PrintWriter(f);
            pw.println("Inventory Report - " + Utils.now());
            pw.println();
            pw.println("Products:");
            List<Product> products = repo.getAllProducts();
            for (Product p : products) {
                pw.println(String.format("%s | %s | qty=%d | price=%s", p.getSku(), p.getName(), p.getQuantity(), Utils.fmtMoney(p.getPrice())));
            }
            pw.println();
            pw.println("Sales:");
            List<SalesRecord> sales = repo.getAllSales();
            for (SalesRecord s : sales) {
                pw.println(s.toString());
            }
            pw.close();
        } catch (Exception e) {
            System.err.println("Report generation failed: " + e.getMessage());
        }
    }
}
