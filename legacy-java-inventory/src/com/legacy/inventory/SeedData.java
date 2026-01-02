
package com.legacy.inventory;

/**
 * Seeds sample data when the products file is missing or empty.
 */
public class SeedData {

    public static void ensureSeeded(LegacyRepository repo) {
        if (repo.getAllProducts().isEmpty()) {
            repo.addProduct(new Product("SKU-1001", "Acme Widget", 50, 9.99));
            repo.addProduct(new Product("SKU-1002", "Gadget Plus", 30, 19.50));
            repo.addProduct(new Product("SKU-2001", "Replacement Part A", 150, 2.25));
            repo.addProduct(new Product("SKU-3001", "Deluxe Thingamajig", 5, 199.99));
        }
    }
}
