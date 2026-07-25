import java.util.Scanner;
import java.io.*;

public class ProductManagementSystem {
    private static final String PRODUCTS_FILE = "products.txt";
    
    private static Product[] products = new Product[100]; 
    private static Scanner sc = new Scanner(System.in);
    private static String currentUser = null;
    private static int productCount = 0;

    public static void main(String[] args) {
        login();
        if (currentUser != null) {
            loadProducts();
            showMenu();
            saveProducts();
        } else {
            System.out.println("Login failed. Exiting program.");
        }
        sc.close();
    }

    private static void login() {
        System.out.println("Welcome to Product Management System");
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();
    
        if (username.equals("admin") && password.equals("admin")) {
            System.out.println("Login successful!");
            currentUser = username;
        } else {
            System.out.println("Login failed. Invalid username or password.");
        }
    }

    private static void showMenu() {
        int choice;
        do {
            System.out.println("\nMenu:");
            System.out.println("1. Upload a Product");
            System.out.println("2. Get a Product");
            System.out.println("3. Logout");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    uploadProduct();
                    break;
                case 2:
                    getProduct();
                    break;
                case 3:
                    logout();
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a valid option.");
            }
        } while (choice != 3);
    }
    private static void uploadProduct() {
        System.out.println("\nEnter product details to upload:");

        System.out.print("Product Name: ");
        String productName = sc.nextLine().trim();

        System.out.print("Type of Product (give/rent): ");
        String productType = sc.nextLine().trim().toLowerCase();

        if (productType.equals("give")) {
            System.out.print("Giver Name: ");
            String giverName = sc.nextLine().trim();

            System.out.print("Giver Contact: ");
            String giverContact = sc.nextLine().trim();

            products[productCount++] = new GiveProduct(productName, giverName, giverContact);
            System.out.println("Product uploaded successfully.");
        } else if (productType.equals("rent")) {
            System.out.print("Renter Name: ");
            String renterName = sc.nextLine().trim();

            System.out.print("Renter Contact: ");
            String renterContact = sc.nextLine().trim();

            products[productCount++] = new RentProduct(productName, renterName, renterContact);
            System.out.println("Product uploaded successfully.");
        } else {
            System.out.println("Invalid product type. Please specify 'give' or 'rent'.");
        }
    }

    private static void getProduct() {
        System.out.print("\nEnter the name of the product to get: ");
        String productName = sc.nextLine().trim().toLowerCase();

        boolean found = false;
        for (int i = 0; i < productCount; i++) {
            if (products[i].getName().equalsIgnoreCase(productName)) {
                Product product = products[i];
                System.out.println("\nProduct Name: " + product.getName());
                System.out.println(product.getProductDetails());
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Product not found!");
        }
    }


    private static void logout() {
        currentUser = null;
        System.out.println("Logged out successfully.");
    }

    private static void loadProducts() {
        try (BufferedReader reader = new BufferedReader(new FileReader(PRODUCTS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length > 0) {
                    String type = parts[0];
                    String name = parts[1];
                    if (type.equals("give") && parts.length == 4) {
                        String giverName = parts[2];
                        String giverContact = parts[3];
                        products[productCount++] = new GiveProduct(name, giverName, giverContact);
                    } else if (type.equals("rent") && parts.length == 4) {
                        String renterName = parts[2];
                        String renterContact = parts[3];
                        products[productCount++] = new RentProduct(name, renterName, renterContact);
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void saveProducts() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(PRODUCTS_FILE))) {
            for (int i = 0; i < productCount; i++) {
                Product product = products[i];
                writer.write(product.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}