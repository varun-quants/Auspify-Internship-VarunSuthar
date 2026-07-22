import java.util.List;
import java.util.Scanner;

/**
 * Main.java
 *
 * Task 3 - Inventory Management System
 * Auspify Software Development Internship
 *
 * Console app that tracks stock items: add, update stock in/out,
 * delete, search/filter, and a simple report with low-stock warnings.
 *
 * Same layered approach as before:
 *   Item             -> model
 *   InventoryService -> logic
 *   Main             -> menu / input only
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final InventoryService service = new InventoryService();

    public static void main(String[] args) {
        System.out.println("====================================");
        System.out.println("     INVENTORY MANAGEMENT SYSTEM");
        System.out.println("====================================");

        // A couple of sample items so the menu has something to show
        // right away without manual entry.
        service.addItem("Wireless Mouse", "Electronics", 20, 12.99);
        service.addItem("Notebook", "Stationery", 4, 1.50);

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> addItem();
                case 2 -> stockIn();
                case 3 -> stockOut();
                case 4 -> deleteItem();
                case 5 -> viewAllItems();
                case 6 -> searchAndFilter();
                case 7 -> viewReport();
                case 8 -> {
                    System.out.println("Exiting... Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid choice, try again.\n");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1. Add Item");
        System.out.println("2. Stock In (add quantity)");
        System.out.println("3. Stock Out (remove quantity)");
        System.out.println("4. Delete Item");
        System.out.println("5. View All Items");
        System.out.println("6. Search / Filter Items");
        System.out.println("7. Generate Report");
        System.out.println("8. Exit");
    }

    private static void addItem() {
        System.out.println("\n-- Add New Item --");
        String name = readLine("Item Name: ");
        String category = readLine("Category: ");
        int qty = readInt("Initial Quantity: ");
        double price = readDouble("Unit Price: ");

        Item item = service.addItem(name, category, qty, price);
        System.out.println("Item added! ID: " + item.getItemId());
    }

    private static void stockIn() {
        System.out.println("\n-- Stock In --");
        int id = readInt("Item ID: ");
        int amount = readInt("Quantity to add: ");
        System.out.println(service.updateStock(id, Math.abs(amount)));
    }

    private static void stockOut() {
        System.out.println("\n-- Stock Out --");
        int id = readInt("Item ID: ");
        int amount = readInt("Quantity to remove: ");
        System.out.println(service.updateStock(id, -Math.abs(amount)));
    }

    private static void deleteItem() {
        System.out.println("\n-- Delete Item --");
        int id = readInt("Item ID: ");
        boolean removed = service.deleteItem(id);
        System.out.println(removed ? "Item deleted." : "No item found with that ID.");
    }

    private static void viewAllItems() {
        System.out.println("\n-- All Items --");
        if (service.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }
        printTableHeader();
        for (Item i : service.getAllItems()) {
            System.out.println(i);
        }
    }

    private static void searchAndFilter() {
        System.out.println("\n-- Search / Filter --");
        System.out.println("1. Search by name");
        System.out.println("2. Filter by category");
        System.out.println("3. Show low-stock items only");
        int option = readInt("Choose an option: ");

        List<Item> results;
        switch (option) {
            case 1 -> {
                String keyword = readLine("Enter name (or part of it): ");
                results = service.searchByName(keyword);
            }
            case 2 -> {
                String category = readLine("Enter category: ");
                results = service.filterByCategory(category);
            }
            case 3 -> results = service.getLowStockItems();
            default -> {
                System.out.println("Invalid option.");
                return;
            }
        }

        if (results.isEmpty()) {
            System.out.println("No matching items found.");
            return;
        }
        printTableHeader();
        for (Item i : results) {
            System.out.println(i);
        }
    }

    private static void viewReport() {
        System.out.println("\n-- Inventory Report --");
        System.out.println(service.generateReport());
    }

    private static void printTableHeader() {
        System.out.printf("%-5s %-20s %-15s %-8s %-10s%n",
                "ID", "Name", "Category", "Qty", "Price");
        System.out.println("---------------------------------------------------------");
    }

    // ---------------- Input helpers ----------------

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
