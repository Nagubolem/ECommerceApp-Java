package service;
import dao.ProductDAO;
import model.Product;
import java.util.*;

public class UserService {
    ProductDAO dao = new ProductDAO();
    Scanner sc = new Scanner(System.in);
    List<Product> cart = new ArrayList<>();

    public void userMenu() {
        int choice;
        do {
            System.out.println("\n=== Customer Menu ===");
            System.out.println("1. View Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Checkout");
            System.out.println("5. Logout");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> viewProducts();
                case 2 -> addToCart();
                case 3 -> viewCart();
                case 4 -> checkout();
            }
        } while (choice != 5);
    }

    public void viewProducts() {
        System.out.printf("%-5s %-20s %-10s %-5s\n", "ID", "Name", "Price", "Qty");
        for (Product p : dao.getAllProducts()) {
            System.out.println(p);
        }
    }

    public void addToCart() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        Product p = dao.getProductById(id);
        if (p != null && p.getQuantity() > 0) {
            cart.add(p);
            System.out.println("Added to cart!");
        } else {
            System.out.println("Product not available.");
        }
    }

    public void viewCart() {
        if (cart.isEmpty()) System.out.println("Cart is empty!");
        else {
            double total = 0;
            System.out.printf("%-5s %-20s %-10s\n", "ID", "Name", "Price");
            for (Product p : cart) {
                System.out.printf("%-5d %-20s %-10.2f\n", p.getId(), p.getName(), p.getPrice());
                total += p.getPrice();
            }
            System.out.println("Total: $" + total);
        }
    }

    public void checkout() {
        if (cart.isEmpty()) {
            System.out.println("Cart is empty!");
            return;
        }
        double total = 0;
        for (Product p : cart) {
            total += p.getPrice();
            dao.updateProductQuantity(p.getId(), p.getQuantity() - 1);
        }
        System.out.println("Order placed successfully! Total amount: $" + total);
        cart.clear();
    }
}
