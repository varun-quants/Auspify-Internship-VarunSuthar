/**
 * Item.java
 *
 * Represents one product in the inventory (e.g. a warehouse item).
 * Task 3 - Inventory Management System (Auspify Internship)
 */
public class Item {

    private static int idCounter = 1;

    // Below this quantity we flag the item as "LOW STOCK" in reports.
    // Made it a constant so it's easy to change in one place.
    public static final int LOW_STOCK_THRESHOLD = 5;

    private final int itemId;
    private String name;
    private String category;
    private int quantity;
    private double unitPrice;

    public Item(String name, String category, int quantity, double unitPrice) {
        this.itemId = idCounter++;
        this.name = name;
        this.category = category;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    // ---------- Getters ----------
    public int getItemId() {
        return itemId;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public double getTotalValue() {
        return quantity * unitPrice;
    }

    // ---------- Setters ----------
    public void setName(String name) {
        this.name = name;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    /**
     * Adjusts quantity up or down (positive = stock in, negative = stock out).
     * Won't let stock go below zero.
     * Returns true if the change was applied successfully.
     */
    public boolean adjustQuantity(int change) {
        int newQuantity = quantity + change;
        if (newQuantity < 0) {
            return false; // not enough stock to remove that much
        }
        quantity = newQuantity;
        return true;
    }

    public boolean isLowStock() {
        return quantity <= LOW_STOCK_THRESHOLD;
    }

    @Override
    public String toString() {
        String flag = isLowStock() ? " (LOW STOCK)" : "";
        return String.format("%-5d %-20s %-15s %-8d %-10.2f%s",
                itemId, name, category, quantity, unitPrice, flag);
    }
}
