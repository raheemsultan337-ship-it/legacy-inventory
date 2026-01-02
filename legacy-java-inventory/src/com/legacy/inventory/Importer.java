
package com.legacy.inventory;

import java.io.*;

/**
 * Simple importer that reads a CSV and appends products (legacy style).
 */
public class Importer {

    public static int importProducts(String csvPath) {
        File f = new File(csvPath);
        if (!f.exists()) return 0;
        BufferedReader br = null;
        int count = 0;
        try {
            br = new BufferedReader(new FileReader(f));
            String line;
            LegacyRepository repo = LegacyRepository.getInstance();
            while ((line = br.readLine()) != null) {
                String[] parts = CSVUtil.split(line);
                if (parts.length < 4) continue;
                String sku = parts[0];
                String name = parts[1];
                int qty = Utils.parseInt(parts[2], 0);
                double price = Double.parseDouble(parts[3]);
                repo.addProduct(new Product(sku, name, qty, price));
                count++;
            }
        } catch (Exception e) {
            System.err.println("Import failed: " + e.getMessage());
        } finally {
            try { if (br != null) br.close(); } catch (IOException e) {}
        }
        return count;
    }
}
