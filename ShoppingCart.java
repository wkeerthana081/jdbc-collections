import java.util.ArrayList;
import java.util.Scanner;
class Product {
    String productName;
    double price;
    int quantity;
    Product(String productName, double price, int quantity) {
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }
    void displayDetails() {
        System.out.println("Product Name: " + productName);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total: " + (price * quantity));
        System.out.println("----------------------");
    }
}
public class ShoppingCart {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Product> cart = new ArrayList<>();
        int choice;
        do {
            System.out.println("\n===== SHOPPING CART =====");
            System.out.println("1. Add Product");
            System.out.println("2. Remove Product");
            System.out.println("3. Update Product Quantity");
            System.out.println("4. Calculate Total Amount");
            System.out.println("5. Display Shopping Cart");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    sc.nextLine();
                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();
                    System.out.print("Enter Quantity: ");
                    int quantity = sc.nextInt();
                    cart.add(new Product(name, price, quantity));
                    System.out.println("Product added successfully!");
                    break;
                case 2:
                    sc.nextLine();
                    System.out.print("Enter Product Name to remove: ");
                    String removeName = sc.nextLine();
                    boolean found = false;
                    for (int i = 0; i < cart.size(); i++) {
                        if (cart.get(i).productName.equalsIgnoreCase(removeName)) {
                            cart.remove(i);
                            System.out.println("Product removed successfully!");
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Product not found!");
                    }
                    break;
                case 3:
                    sc.nextLine();
                    System.out.print("Enter Product Name: ");
                    String updateName = sc.nextLine();
                    found = false;
                    for (Product p : cart) {
                        if (p.productName.equalsIgnoreCase(updateName)) {
                            System.out.print("Enter New Quantity: ");
                            p.quantity = sc.nextInt();
                            System.out.println("Quantity updated successfully!");
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Product not found!");
                    }
                    break;
                case 4:
                    double total = 0;
                    for (Product p : cart) {
                        total += p.price * p.quantity;
                    }
                    System.out.println("Total Cart Amount: " + total);
                    break;
                case 5:
                    if (cart.isEmpty()) {
                        System.out.println("Shopping cart is empty!");
                    } else {
                        System.out.println("===== CART DETAILS =====");
                        for (Product p : cart) {
                            p.displayDetails();
                        }
                    }
                    break;
                case 6:
                    System.out.println("Exiting Shopping Cart...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 6);
        sc.close();
    }
}
