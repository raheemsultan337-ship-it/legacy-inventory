
package com.legacy.inventory;

import java.util.List;
import java.util.Scanner;

/**
 * Very simple command-line interface. Uses Scanner and prints directly to stdout.
 */
public class CLI {
    private final LegacyRepository repo;
    private final Scanner scanner = new Scanner(System.in);

    public CLI(LegacyRepository repo) {
        this.repo = repo;
    }

    public void run() {
        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();
            try {
                if ("1".equals(choice)) addProduct();
                else if ("2".equals(choice)) listProducts();
                else if ("3".equals(choice)) sellProduct();
                else if ("4".equals(choice)) showSales();
                else if ("5".equals(choice)) searchProduct();
                else if ("6".equals(choice)) deleteProduct();
                else if ("0".equals(choice)) { break; }
                else System.out.println("Unknown choice. Try again.");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void printMenu() {
        System.out.println();
        System.out.println("1) Add product");
        System.out.println("2) List products");
        System.out.println("3) Sell product");
        System.out.println("4) Show sales");
        System.out.println("5) Search product");
        System.out.println("6) Delete product");
        System.out.println("0) Exit");
        System.out.print("Choice: ");
    }

    private void addProduct() {
        System.out.print("Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("SKU (unique): ");
        String sku = scanner.nextLine().trim();
        System.out.print("Quantity (integer): ");
        int qty = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Price (double): ");
        double price = Double.parseDouble(scanner.nextLine().trim());
        Product p = new Product(sku, name, qty, price);
        repo.addProduct(p);
        System.out.println("Added: " + p);
    }

    private void listProducts() {
        List<Product> list = repo.getAllProducts();
        System.out.println("Products (" + list.size() + "):");
        for (Product p : list) {
            System.out.println(" - " + p);
        }
    }

    private void sellProduct() {
        System.out.print("SKU to sell: ");
        String sku = scanner.nextLine().trim();
        System.out.print("Quantity: ");
        int qty = Integer.parseInt(scanner.nextLine().trim());
        SalesRecord r = repo.sell(sku, qty);
        if (r != null) System.out.println("Sold: " + r);
        else System.out.println("Sale failed (insufficient stock or unknown SKU).");
    }

    private void showSales() {
        List<SalesRecord> list = repo.getAllSales();
        System.out.println("Sales (" + list.size() + "):");
        for (SalesRecord s : list) {
            System.out.println(" - " + s);
        }
    }

    private void searchProduct() {
        System.out.print("Search term: ");
        String term = scanner.nextLine().trim();
        List<Product> found = repo.searchProducts(term);
        System.out.println("Found " + found.size() + " products:");
        for (Product p : found) System.out.println(" - " + p);
    }

    private void deleteProduct() {
        System.out.print("SKU to delete: ");
        String sku = scanner.nextLine().trim();
        boolean ok = repo.deleteProduct(sku);
        System.out.println(ok ? "Deleted." : "Not found.");
    }
}
