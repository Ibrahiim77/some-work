import java.io.*;
import java.util.Scanner;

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

    public Item() {

    }

    public void addItem(String ItemsFile, Scanner sc) {
        try {
            System.out.println("Enter item name:");
            String name = sc.nextLine();

            System.out.println("Enter item ID:");
            int ID = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter item quantity:");
            int quantity = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter item price:");
            double price = sc.nextDouble();
            sc.nextLine();

            System.out.println("Enter item category:");
            String category = sc.nextLine();

            Item newItem = new Item(name, ID, quantity, price, category);

            FileWriter fileWriter = new FileWriter(ItemsFile, true);
            fileWriter.write(newItem.getName() + "," + newItem.getID() + "," + newItem.getQuantity() + "," + newItem.getPrice() + "," + newItem.getCategory() + "\n");
            fileWriter.close();
            System.out.println("Item added successfully.");

        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }

    public void updateQuantity(String itemsFile, Scanner sc) {
        try {
            System.out.println("Enter item ID to update quantity:");
            int itemID = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter new quantity:");
            int newQuantity = sc.nextInt();
            sc.nextLine();

            File inputFile = new File(itemsFile);
            File tempFile = new File("temp.txt");

            try (Scanner file_sc = new Scanner(inputFile);
                 PrintWriter writer = new PrintWriter(tempFile)) {

                while (file_sc.hasNextLine()) {
                    String currentLine = file_sc.nextLine();
                    String[] parts = currentLine.split(",");
                    int currentID = Integer.parseInt(parts[1]);
                    if (currentID == itemID) {
                        parts[2] = Integer.toString(newQuantity);
                        currentLine = String.join(",", parts);
                    }
                    writer.println(currentLine);
                }
            }

            inputFile.delete();
            tempFile.renameTo(inputFile);

            System.out.println("Quantity updated successfully.");
        } catch (IOException e) {
            System.out.println("Error updating quantity: " + e.getMessage());
        }
    }


    public void updatePrice(String FILE_NAME, Scanner scanner) {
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

    public void displayItemDetails(String FILE_NAME, Scanner scanner) {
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
}
