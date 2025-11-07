package main;
import dao.UserDAO;
import model.User;
import service.ProductService;
import service.UserService;

import java.util.Scanner;

public class ECommerceApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UserDAO userDAO = new UserDAO();
        ProductService adminService = new ProductService();
        UserService userService = new UserService();

        while (true) {
            System.out.println("\n=== E-Commerce Console App ===");
            System.out.println("1. Admin Login");
            System.out.println("2. Customer Login");
            System.out.println("3. Register");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Username: ");
                    String uname = sc.next();
                    System.out.print("Password: ");
                    String pass = sc.next();
                    User admin = userDAO.login(uname, pass);
                    if (admin != null && admin.getRole().equals("ADMIN"))
                        adminService.adminMenu();
                    else System.out.println("Invalid Admin credentials!");
                }
                case 2 -> {
                    System.out.print("Username: ");
                    String uname = sc.next();
                    System.out.print("Password: ");
                    String pass = sc.next();
                    User user = userDAO.login(uname, pass);
                    if (user != null && user.getRole().equals("CUSTOMER"))
                        userService.userMenu();
                    else System.out.println("Invalid Customer credentials!");
                }
                case 3 -> {
                    System.out.print("Choose Username: ");
                    String uname = sc.next();
                    System.out.print("Choose Password: ");
                    String pass = sc.next();
                    if (userDAO.register(uname, pass))
                        System.out.println("Registered successfully!");
                }
                case 4 -> {
                    System.out.println("Goodbye!");
                    sc.close();
                    System.exit(0);
                }
            }
        }
    }
}
