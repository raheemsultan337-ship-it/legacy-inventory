
package com.legacy.inventory;

/**
 * Simple product DTO.
 */
public class Product {
    private String sku;
    private String name;
    private int quantity;
    private double price;

    public Product(String sku, String name, int quantity, double price) {
        this.sku = sku;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    public String getSku() { return sku; }
    public String getName() { return name; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }

    public void setQuantity(int q) { this.quantity = q; }

    @Override
    public String toString() {
        return String.format("%s | %s | qty=%d | price=%.2f", sku, name, quantity, price);
    }
}
