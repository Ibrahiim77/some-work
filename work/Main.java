import java.io.*;
import java.util.*;

class Item {
    private String name;
    private int ID;
    private int quantity;
    private double price;
    private String category;

    public Item(String name, int ID, int quantity, double price, String category) {
        this.name = name;
        this.ID = ID;
        this.quantity = quantity;
        this.price = price;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public int getID() {
        return ID;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    public void updateQuantity(int newQuantity) {
        quantity = newQuantity;
    }

    public void updatePrice(double newPrice) {
        price = newPrice;
    }

    public void displayItemDetails() {
        System.out.println("Item Name: " + name);
        System.out.println("Item ID: " + ID);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price: " + price);
        System.out.println("Category: " + category);
    }
}

public class Main {
    private static final String FILE_NAME = "inventory.txt";
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) {
                file.createNewFile();
            }

            while (true) {
                System.out.println("Choose an option:");
                System.out.println("1. Add Item");
                System.out.println("2. Update Quantity");
                System.out.println("3. Update Price");
                System.out.println("4. Display Item Details");
                System.out.println("5. Customer Order");

                System.out.println("6. Exit");

                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        addItem();
                        break;
                    case 2:
                        updateQuantity();
                        break;
                    case 3:
                        updatePrice();
                        break;
                    case 4:
                        displayItemDetails();
                        break;
                        case 5:
customer();
                        break;
                    case 6:
                        System.out.println("Exiting...");
                        System.exit(0);
                    default:
                        System.out.println("Invalid option, please choose again.");
                }
            }
        } catch (IOException e) {
            System.out.println("Error accessing file: " + e.getMessage());
        }
    }

    private static void addItem() {
        try {
            System.out.println("Enter item name:");
            String name = scanner.nextLine();

            System.out.println("Enter item ID:");
            int ID = scanner.nextInt();
            scanner.nextLine();

            System.out.println("Enter item quantity:");
            int quantity = scanner.nextInt();
            scanner.nextLine();

            System.out.println("Enter item price:");
            double price = scanner.nextDouble();
            scanner.nextLine();

            System.out.println("Enter item category:");
            String category = scanner.nextLine();

            Item newItem = new Item(name, ID, quantity, price, category);

            FileWriter fileWriter = new FileWriter(FILE_NAME, true);
            PrintWriter printWriter = new PrintWriter(fileWriter);
            printWriter.println(newItem.getName() + "," + newItem.getID() + "," + newItem.getQuantity() + "," + newItem.getPrice() + "," + newItem.getCategory());
            printWriter.close();
            System.out.println("Item added successfully.");
        } catch (IOException e) {
            System.out.println("Error adding item: " + e.getMessage());
        }
    }

    private static void updateQuantity() {
        try {
            System.out.println("Enter item ID to update quantity:");
            int itemID = scanner.nextInt();
            scanner.nextLine();

            System.out.println("Enter new quantity:");
            int newQuantity = scanner.nextInt();
            scanner.nextLine();

            File inputFile = new File(FILE_NAME);
            File tempFile = new File("temp.txt");

            BufferedReader reader = new BufferedReader(new FileReader(inputFile));
            BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));

            String lineToRemove = "";
            String currentLine;

            while ((currentLine = reader.readLine()) != null) {
                String[] parts = currentLine.split(",");
                int currentID = Integer.parseInt(parts[1]);
                if (currentID == itemID) {
                    parts[2] = Integer.toString(newQuantity);
                    currentLine = String.join(",", parts);
                }
                writer.write(currentLine + System.getProperty("line.separator"));
            }

            writer.close();
            reader.close();

            inputFile.delete();
            tempFile.renameTo(inputFile);

            System.out.println("Quantity updated successfully.");
        } catch (IOException e) {
            System.out.println("Error updating quantity: " + e.getMessage());
        }
    }

    private static void updatePrice() {
        try {
            System.out.println("Enter item ID to update price:");
            int itemID = scanner.nextInt();
            scanner.nextLine();

            System.out.println("Enter new price:");
            double newPrice = scanner.nextDouble();
            scanner.nextLine();

            File inputFile = new File(FILE_NAME);
            File tempFile = new File("temp.txt");

            BufferedReader reader = new BufferedReader(new FileReader(inputFile));
            BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));

            String lineToRemove = "";
            String currentLine;

            while ((currentLine = reader.readLine()) != null) {
                String[] parts = currentLine.split(",");
                int currentID = Integer.parseInt(parts[1]);
                if (currentID == itemID) {
                    parts[3] = Double.toString(newPrice);
                    currentLine = String.join(",", parts);
                }
                writer.write(currentLine + System.getProperty("line.separator"));
            }

            writer.close();
            reader.close();

            inputFile.delete();
            tempFile.renameTo(inputFile);

            System.out.println("Price updated successfully.");
        } catch (IOException e) {
            System.out.println("Error updating price: " + e.getMessage());
        }
    }

    private static void displayItemDetails() {
        try {
            System.out.println("Enter item ID to display details:");
            int itemID = scanner.nextInt();
            scanner.nextLine();

            BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME));
            String currentLine;

            while ((currentLine = reader.readLine()) != null) {
                String[] parts = currentLine.split(",");
                int currentID = Integer.parseInt(parts[1]);
                if (currentID == itemID) {
                    System.out.println("Item Details:");
                    System.out.println("Name: " + parts[0]);
                    System.out.println("ID: " + parts[1]);
                    System.out.println("Quantity: " + parts[2]);
                    System.out.println("Price: " + parts[3]);
                    System.out.println("Category: " + parts[4]);
                    reader.close();
                    return;
                }
            }

            reader.close();
            System.out.println("Item not found.");
        } catch (IOException e) {
            System.out.println("Error displaying item details: " + e.getMessage());
        }
    }
















    public static void customer(){

        Scanner sc = new Scanner(System.in);



        while (true) {
            System.out.println("Enter name: ");
            String name = sc.nextLine();
            System.out.println("Enter Product ID: ");
            int productId = sc.nextInt();
            System.out.println("Enter Product Price");
            double productPrice = sc.nextInt();
            System.out.println("Enter Product Quantity");
            int productQuantity = sc.nextInt();
            Order customer = new Order(name, productId, productPrice, productQuantity);

            System.out.println("More product");
            String ch = sc.next();
            if (ch.equals("n")) {
                System.out.println("Exiting... ");
                return;            
            }
            sc.nextLine();
            System.out.println(customer.getBill());
            try{
                File file = new File("orders.txt");
                if(file.createNewFile()){
                    System.out.println("File created: orders.txt");
                }
                FileWriter writer = new FileWriter(file, true);
                writer.write("Customer Name: " + customer.getCustomerName() + "\n");
                writer.write("Product ID: " + customer.getProductId() + "\n");
                writer.write("Product Price: " + customer.getProductPrice() + "\n");
                writer.write("Product Quantity: " + customer.getProductQuantity() + "\n");
                writer.write("Total Bill: " + customer.getBill() + "\n\n");
                writer.close();
                System.out.println("Order details written to file successfully");
            }
            catch (IOException e){
            System.out.println("An error occurred: " + e.getMessage());
            }
        }
    }

}