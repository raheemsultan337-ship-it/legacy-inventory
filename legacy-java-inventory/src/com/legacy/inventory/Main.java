
package com.legacy.inventory;

import java.util.Scanner;

/**
 * Main entry point for the legacy Inventory & Sales System.
 * Very minimal CLI, reads/writes CSV files in ./data/
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("Legacy Inventory & Sales System - Starting...");
        try {
            DataFolder.ensureDataFolder();
            LegacyRepository repo = LegacyRepository.getInstance();
            repo.loadAll();

            CLI cli = new CLI(repo);
            SeedData.ensureSeeded(repo);
            cli.run();
            // run admin panel for extra legacy interactions
            LegacyAdminPanel admin = new LegacyAdminPanel(repo);
            System.out.println("Run admin panel? (y/N)");
            java.util.Scanner s = new java.util.Scanner(System.in);
            String an = s.nextLine().trim();
            if ("y".equalsIgnoreCase(an)) admin.interactive();
            repo.saveAll();
        } catch (Exception e) {
            System.err.println("Fatal error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            System.out.println("Shutting down.");
        }
    }
}
