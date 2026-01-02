
package com.legacy.inventory;

import java.util.List;
import java.util.Scanner;

/**
 * A bulky old admin panel class with many responsibilities (intentional).
 * This is to create a bigger legacy code footprint for refactoring practice.
 */
public class LegacyAdminPanel {
    private LegacyRepository repo;
    private Scanner scanner = new Scanner(System.in);

    public LegacyAdminPanel(LegacyRepository repo) {
        this.repo = repo;
    }

    public void interactive() {
        while (true) {
            printAdminMenu();
            String c = scanner.nextLine().trim();
            if ("q".equalsIgnoreCase(c)) break;
            try {
                if ("1".equals(c)) changePrice();
                else if ("2".equals(c)) restock();
                else if ("3".equals(c)) purgeLowStock();
                else if ("4".equals(c)) runReport();
                else System.out.println("Unknown");
            } catch (Exception e) {
                System.out.println("Admin error: " + e.getMessage());
            }
        }
    }

    private void printAdminMenu() {
        System.out.println("Admin - 1) Change price 2) Restock 3) Purge low stock 4) Run report q) Quit");
        System.out.print("Choice: ");
    }

    private void changePrice() {
        System.out.print("SKU: ");
        String sku = scanner.nextLine().trim();
        Product p = repo.findProduct(sku);
        if (p == null) { System.out.println("Not found"); return; }
        System.out.print("New price: ");
        double np = Double.parseDouble(scanner.nextLine().trim());
        // reflectively set price (simulating legacy hack)
        try {
            java.lang.reflect.Field f = Product.class.getDeclaredField("price");
            f.setAccessible(true);
            f.setDouble(p, np);
            System.out.println("Price updated");
        } catch (Exception e) {
            System.out.println("Failed to update price: " + e.getMessage());
        }
    }

    private void restock() {
        System.out.print("SKU: ");
        String sku = scanner.nextLine().trim();
        Product p = repo.findProduct(sku);
        if (p == null) { System.out.println("Not found"); return; }
        System.out.print("Add quantity: ");
        int q = Integer.parseInt(scanner.nextLine().trim());
        p.setQuantity(p.getQuantity() + q);
        System.out.println("Restocked. New qty=" + p.getQuantity());
    }

    private void purgeLowStock() {
        System.out.print("Threshold: ");
        int t = Integer.parseInt(scanner.nextLine().trim());
        List<Product> all = repo.getAllProducts();
        for (Product p : all) {
            if (p.getQuantity() < t) {
                repo.deleteProduct(p.getSku());
                System.out.println("Purged " + p.getSku());
            }
        }
    }

    private void runReport() {
        ReportGenerator.generateSummary(repo);
        System.out.println("Report generated to data/report.txt");
    }
}
