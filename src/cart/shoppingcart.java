package cart;

import java.util.*;
import products.product;

public class shoppingcart {

    private List<CartItem> items = new ArrayList<>();

    // Add product to cart
    public void add(product product, int qty) {

        for (CartItem item : items) {
            if (item.getProduct().getId().equalsIgnoreCase(product.getId())) {
                item.setQuantity(item.getQuantity() + qty);
                return;
            }
        }
        items.add(new CartItem(product, qty));
    }

    // Remove product from cart
    public void removeItem(String productId) {

        Iterator<CartItem> iterator = items.iterator();

        while (iterator.hasNext()) {
            CartItem item = iterator.next();

            if (item.getProduct().getId().equalsIgnoreCase(productId)) {
                iterator.remove();
                System.out.println("✅ Product removed from cart");
                return;
            }
        }
        System.out.println("❌ Product not found in cart");
    }

    // Display cart
    public void displayCart() {

        if (items.isEmpty()) {
            System.out.println("🛒 Cart is empty");
            return;
        }

        System.out.printf("%-10s %-20s %-10s %-5s %-10s\n",
                "ID", "Name", "Price", "Qty", "Total");
        System.out.println("------------------------------------------------");

        for (CartItem item : items) {
            product p = item.getProduct();
            System.out.printf("%-10s %-20s ₹%-9.2f %-5d ₹%-9.2f\n",
                    p.getId(), p.getName(), p.finalPrice(),
                    item.getQuantity(), item.getTotal());
        }

        System.out.println("------------------------------------------------");
        System.out.println("Total Amount: ₹" + getTotal());
    }

    // Calculate total
    public double getTotal() {
        double total = 0;
        for (CartItem item : items) {
            total += item.getTotal();
        }
        return total;
    }
}
