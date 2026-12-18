// Assignment 1, Alizhan Gabdushev, SE2607
package coffeeshop;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Product product1 = new Product("Cappuccino", 1200, 10);
        Product product2 = new Product("Latte", 1400, 8);
        Product product3 = new Product();

        System.out.println("=== COFFEE SHOP ===");
        System.out.println("Enter a new product:");

        try {
            System.out.print("Name: ");
            String name = scanner.nextLine();
            System.out.print("Price (KZT): ");
            double price = scanner.nextDouble();
            System.out.print("Stock: ");
            int stock = scanner.nextInt();

            System.out.println("\nBefore: " + product3.getName()
                    + ", " + product3.getPrice() + " KZT, stock: " + product3.getStock());

            product3.setName(name);
            product3.setPrice(price);
            product3.setStock(stock);

            System.out.println("After: " + product3.getName()
                    + ", " + product3.getPrice() + " KZT, stock: " + product3.getStock());
        } catch (InputMismatchException e) {
            System.out.println("Error: Enter a numeric price and stock.");
            scanner.close();
            return;
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            scanner.close();
            return;
        }

        System.out.println("\n=== PRODUCT LIST ===");
        Product[] products = {product1, product2, product3};

        for (Product product : products) {
            System.out.println(product.getName() + " | " + product.getPrice()
                    + " KZT | stock: " + product.getStock()
                    + " | stock value: " + product.calculateStockValue() + " KZT");
        }

        System.out.println("Total products created: " + Product.getProductCount());

        Customer customer = new Customer("Alizhan", 90, true);

        System.out.println("\n=== CUSTOMER ===");
        System.out.println("Name: " + customer.getName());
        System.out.println("Member: " + customer.isMember());
        System.out.println("Points before: " + customer.getPoints());
        System.out.println("Discount before: " + customer.calculateDiscount() + "%");

        customer.addPoints(20);

        System.out.println("Points after: " + customer.getPoints());
        System.out.println("Discount after: " + customer.calculateDiscount() + "%");

        Order order = new Order(product1.getName(), 2, product1.getPrice(), false);

        System.out.println("\n=== ORDER ===");
        System.out.println("Product: " + order.getProductName());
        System.out.println("Quantity: " + order.getQuantity());
        System.out.println("Unit price: " + order.getUnitPrice() + " KZT");
        System.out.println("Total: " + order.calculateTotal() + " KZT");
        System.out.println("Paid before: " + order.isPaid());

        if (product1.sell(order.getQuantity())) {
            order.pay();
            System.out.println("Paid after: " + order.isPaid());
            System.out.println("Remaining stock: " + product1.getStock());
        } else {
            System.out.println("Not enough stock.");
        }

        scanner.close();
    }
}
