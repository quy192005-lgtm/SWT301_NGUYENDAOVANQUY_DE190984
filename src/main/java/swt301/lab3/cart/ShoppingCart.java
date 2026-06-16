package swt301.lab3.cart;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ShoppingCart {

    private final List<Item> items = new ArrayList<>();
    private double subtotal = 0;
    private double discountMultiplier = 1;

    public void addItem(String name, double price, int quantity) {
        String itemName = validateName(name);

        if (!Double.isFinite(price) || price < 0) {
            throw new IllegalArgumentException("Price must not be negative");
        }

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }

        Item item = new Item(itemName, price, quantity);

        if (!Double.isFinite(item.getSubtotal())) {
            throw new IllegalArgumentException("Item subtotal must be finite");
        }

        items.add(item);
        subtotal += item.getSubtotal();
    }

    public boolean removeItem(String name) {
        String itemName = validateName(name);

        Iterator<Item> iterator = items.iterator();

        while (iterator.hasNext()) {
            Item item = iterator.next();

            if (item.getName().equalsIgnoreCase(itemName)) {
                subtotal -= item.getSubtotal();
                iterator.remove();
                return true;
            }
        }

        return false;
    }

    public double applyDiscount(double percent) {
        if (!Double.isFinite(percent) || percent < 0 || percent > 1) {
            throw new IllegalArgumentException("Discount percent must be between 0 and 1");
        }

        discountMultiplier *= 1 - percent;
        return getTotalPrice();
    }

    public void checkout() {
        System.out.println("Total: " + getTotalPrice());

        items.clear();
        subtotal = 0;
        discountMultiplier = 1;
    }

    public double getTotalPrice() {
        return subtotal * discountMultiplier;
    }

    public int getItemCount() {
        return items.size();
    }

    private String validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Item name must not be empty");
        }

        return name.trim();
    }

    private static class Item {
        private final String name;
        private final double price;
        private final int quantity;

        public Item(String name, double price, int quantity) {
            this.name = name;
            this.price = price;
            this.quantity = quantity;
        }

        public String getName() {
            return name;
        }

        public double getSubtotal() {
            return price * quantity;
        }
    }
}
