package service;
import dao.ProductDAO;
import model.Product;
import java.util.*;

public class ProductService {
    ProductDAO dao = new ProductDAO();
    Scanner sc = new Scanner(System.in);

    public void adminMenu() {
        int choice;
        do {
            System.out.println("\n=== Admin Menu ===");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Remove Product");
            System.out.println("4. Logout");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> addProduct();
                case 2 -> viewProducts();
                case 3 -> removeProduct();
            }
        } while (choice != 4);
    }

    public void addProduct() {
        System.out.print("Enter name: ");
        sc.nextLine();
        String name = sc.nextLine();
        System.out.print("Enter price: ");
        double price = sc.nextDouble();
        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();
        dao.addProduct(new Product(name, price, qty));
    }

    public void viewProducts() {
        System.out.printf("%-5s %-20s %-10s %-5s\n", "ID", "Name", "Price", "Qty");
        for (Product p : dao.getAllProducts()) {
            System.out.println(p);
        }
    }

    public void removeProduct() {
        System.out.print("Enter Product ID to remove: ");
        int id = sc.nextInt();
        dao.removeProduct(id);
    }
}
