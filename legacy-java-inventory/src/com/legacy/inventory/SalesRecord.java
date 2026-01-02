
package com.legacy.inventory;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Sales record for each sale.
 */
public class SalesRecord {
    private String sku;
    private int quantity;
    private double total;
    private long timestamp;

    public SalesRecord(String sku, int quantity, double total) {
        this.sku = sku;
        this.quantity = quantity;
        this.total = total;
        this.timestamp = System.currentTimeMillis();
    }

    public String getSku() { return sku; }
    public int getQuantity() { return quantity; }
    public double getTotal() { return total; }
    public long getTimestamp() { return timestamp; }

    @Override
    public String toString() {
        Date d = new Date(timestamp);
        SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return String.format("%s | qty=%d | total=%.2f | at=%s", sku, quantity, total, fmt.format(d));
    }
}
