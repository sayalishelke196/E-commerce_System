package com.ecommerce;

import java.util.*;
import products.*;
import cart.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        shoppingcart cart = new shoppingcart();

        Map<String, product> products = new HashMap<>();
        products.put("E001", new ElectronicProduct("E001", "Smartphone", 50000));
        products.put("C001", new ClothingProduct("C001", "T-Shirt", 1200));
        products.put("B001", new BookProduct("B001", "Java Book", 800));

        int choice;

        do {
            System.out.println("\n=== E-COMMERCE SYSTEM ===");
            System.out.println("1. View Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Remove Product");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\n=== PRODUCTS ===");
                    for (product p : products.values()) {
                        System.out.println(p.getId() + " | " + p.getName()
                                + " | ₹" + p.finalPrice());
                    }
                    break;

                case 2:
                    System.out.print("Enter Product ID: ");
                    String id = sc.next();
                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();

                    if (products.containsKey(id)) {
                        cart.add(products.get(id), qty);
                        System.out.println("\n=== UPDATED CART ===");
                        cart.displayCart();   
                    } else {
                        System.out.println("❌ Invalid Product ID");
                    }
                    break;

                case 3:
                    cart.displayCart();
                    break;

                case 4:
                    System.out.print("Enter Product ID to remove: ");
                    String rid = sc.next();
                    cart.removeItem(rid);
                    System.out.println("\n=== UPDATED CART ===");
                    cart.displayCart();   
                    break;

                case 5:
                    System.out.println("Thank you for shopping!");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 5);

        sc.close();
    }
}
