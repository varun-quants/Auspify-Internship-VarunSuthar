import java.util.ArrayList;
import java.util.List;

/**
 * InventoryService.java
 *
 * Handles all the inventory logic - adding items, updating stock levels,
 * searching/filtering, and putting together the reports.
 *
 * Kept as an in-memory ArrayList for this task, same as my other
 * projects. Would swap this for a database layer if I built this
 * out further.
 */
public class InventoryService {

    private final List<Item> items = new ArrayList<>();

    public Item addItem(String name, String category, int quantity, double unitPrice) {
        Item item = new Item(name, category, quantity, unitPrice);
        items.add(item);
        return item;
    }

    public Item findById(int itemId) {
        for (Item i : items) {
            if (i.getItemId() == itemId) {
                return i;
            }
        }
        return null;
    }

    /**
     * Stock IN / Stock OUT in one method - positive change adds stock,
     * negative change removes stock. Keeps the menu simpler than having
     * two nearly-identical methods.
     */
    public String updateStock(int itemId, int change) {
        Item item = findById(itemId);
        if (item == null) {
            return "No item found with ID " + itemId;
        }
        boolean success = item.adjustQuantity(change);
        if (!success) {
            return "Not enough stock! Current quantity is only " + item.getQuantity() + ".";
        }
        String action = change >= 0 ? "added to" : "removed from";
        return Math.abs(change) + " units " + action + " \"" + item.getName() + "\". New quantity: " + item.getQuantity();
    }

    public boolean deleteItem(int itemId) {
        return items.removeIf(i -> i.getItemId() == itemId);
    }

    public List<Item> getAllItems() {
        return items;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    // -------- Search & Filter --------

    public List<Item> searchByName(String keyword) {
        List<Item> results = new ArrayList<>();
        String lower = keyword.toLowerCase();
        for (Item i : items) {
            if (i.getName().toLowerCase().contains(lower)) {
                results.add(i);
            }
        }
        return results;
    }

    public List<Item> filterByCategory(String category) {
        List<Item> results = new ArrayList<>();
        for (Item i : items) {
            if (i.getCategory().equalsIgnoreCase(category)) {
                results.add(i);
            }
        }
        return results;
    }

    public List<Item> getLowStockItems() {
        List<Item> results = new ArrayList<>();
        for (Item i : items) {
            if (i.isLowStock()) {
                results.add(i);
            }
        }
        return results;
    }

    // -------- Reports --------

    /**
     * Builds a short text report: total items, total stock value,
     * and how many items are running low.
     */
    public String generateReport() {
        if (items.isEmpty()) {
            return "No items in inventory yet.";
        }
        int totalQuantity = 0;
        double totalValue = 0;
        for (Item i : items) {
            totalQuantity += i.getQuantity();
            totalValue += i.getTotalValue();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Total distinct items: ").append(items.size()).append("\n");
        sb.append("Total units in stock: ").append(totalQuantity).append("\n");
        sb.append(String.format("Total inventory value: $%.2f%n", totalValue));
        sb.append("Items low on stock (<= ").append(Item.LOW_STOCK_THRESHOLD).append(" units): ")
          .append(getLowStockItems().size());
        return sb.toString();
    }
}
