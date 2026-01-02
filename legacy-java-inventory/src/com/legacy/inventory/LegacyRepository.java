
package com.legacy.inventory;

import java.io.*;
import java.util.*;

/**
 * A legacy repository that stores products and sales to CSV files.
 * Many antiquated patterns here: singletons, public mutable collections, manual parsing.
 */
public class LegacyRepository {
    private static LegacyRepository instance;

    public static synchronized LegacyRepository getInstance() {
        if (instance == null) instance = new LegacyRepository();
        return instance;
    }

    public final Map<String, Product> products = new LinkedHashMap<>();
    public final List<SalesRecord> sales = new ArrayList<>();

    private LegacyRepository() { }

    public void addProduct(Product p) {
        products.put(p.getSku(), p);
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(products.values());
    }

    public List<SalesRecord> getAllSales() {
        return new ArrayList<>(sales);
    }

    public Product findProduct(String sku) {
        return products.get(sku);
    }

    public boolean deleteProduct(String sku) {
        return products.remove(sku) != null;
    }

    public SalesRecord sell(String sku, int qty) {
        Product p = products.get(sku);
        if (p == null) return null;
        if (p.getQuantity() < qty) return null;
        p.setQuantity(p.getQuantity() - qty);
        SalesRecord r = new SalesRecord(sku, qty, qty * p.getPrice());
        sales.add(r);
        return r;
    }

    public List<Product> searchProducts(String term) {
        List<Product> out = new ArrayList<>();
        String t = term.toLowerCase();
        for (Product p : products.values()) {
            if (p.getSku().toLowerCase().contains(t) || p.getName().toLowerCase().contains(t)) out.add(p);
        }
        return out;
    }

    // Persistence: products.csv and sales.csv in ./data/
    public void loadAll() {
        DataFolder.ensureDataFolder();
        loadProducts();
        loadSales();
    }

    public void saveAll() {
        DataFolder.ensureDataFolder();
        saveProducts();
        saveSales();
    }

    private void loadProducts() {
        File f = new File(DataFolder.path("products.csv"));
        if (!f.exists()) return;
        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader(f));
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = CSVUtil.split(line);
                if (parts.length < 4) continue;
                String sku = parts[0];
                String name = parts[1];
                int qty = Integer.parseInt(parts[2]);
                double price = Double.parseDouble(parts[3]);
                Product p = new Product(sku, name, qty, price);
                products.put(sku, p);
            }
        } catch (Exception e) {
            System.err.println("Failed to load products: " + e.getMessage());
        } finally {
            try { if (br != null) br.close(); } catch (IOException e) {}
        }
    }

    private void loadSales() {
        File f = new File(DataFolder.path("sales.csv"));
        if (!f.exists()) return;
        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader(f));
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = CSVUtil.split(line);
                if (parts.length < 4) continue;
                String sku = parts[0];
                int qty = Integer.parseInt(parts[1]);
                double total = Double.parseDouble(parts[2]);
                long ts = Long.parseLong(parts[3]);
                SalesRecord r = new SalesRecord(sku, qty, total);
                // overwrite timestamp via reflection-like hack (legacy style)
                try {
                    java.lang.reflect.Field fts = SalesRecord.class.getDeclaredField("timestamp");
                    fts.setAccessible(true);
                    fts.setLong(r, ts);
                } catch (Exception ignore) {}
                sales.add(r);
            }
        } catch (Exception e) {
            System.err.println("Failed to load sales: " + e.getMessage());
        } finally {
            try { if (br != null) br.close(); } catch (IOException e) {}
        }
    }

    private void saveProducts() {
        File f = new File(DataFolder.path("products.csv"));
        PrintWriter pw = null;
        try {
            pw = new PrintWriter(new FileWriter(f, false));
            for (Product p : products.values()) {
                pw.println(CSVUtil.join(new String[] {
                    p.getSku(), p.getName(), Integer.toString(p.getQuantity()), Double.toString(p.getPrice())
                }));
            }
        } catch (Exception e) {
            System.err.println("Failed to save products: " + e.getMessage());
        } finally {
            if (pw != null) pw.close();
        }
    }

    private void saveSales() {
        File f = new File(DataFolder.path("sales.csv"));
        PrintWriter pw = null;
        try {
            pw = new PrintWriter(new FileWriter(f, false));
            for (SalesRecord r : sales) {
                pw.println(CSVUtil.join(new String[] {
                    r.getSku(), Integer.toString(r.getQuantity()), Double.toString(r.getTotal()), Long.toString(r.getTimestamp())
                }));
            }
        } catch (Exception e) {
            System.err.println("Failed to save sales: " + e.getMessage());
        } finally {
            if (pw != null) pw.close();
        }
    }
}
