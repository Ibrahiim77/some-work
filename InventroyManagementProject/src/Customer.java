import java.io.*;
import java.util.Scanner;
import java.util.*;

class CustomerOrderProcess {
    public void placeOrder(String ItemsFile, String OrdersFile, Scanner sc) {
        try {
            Date currentDate = new Date();
            System.out.println("Enter customer name:");
            String customerName = sc.nextLine();

            System.out.println("Enter item ID:");
            int itemID = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter quantity:");
            int quantity = sc.nextInt();
            sc.nextLine();

            Item item = getItemDetails(ItemsFile, itemID);
            if (item != null) {
                double totalPrice = item.getPrice() * quantity;

                int remainingQuantity = item.getQuantity() - quantity;
                updateInventoryQuantity(ItemsFile, itemID, remainingQuantity);

                FileWriter fileWriter = new FileWriter(OrdersFile, true);
                fileWriter.write(customerName + "," + itemID + "," + quantity + "," + totalPrice + "," + currentDate + "\n");
                fileWriter.close();

                System.out.println("Your Total Bill is "+totalPrice+" PKR");

                System.out.println("Order placed successfully.");
            } else {
                System.out.println("Item not found.");
            }

        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }

    private Item getItemDetails(String ItemsFile, int itemID) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader(ItemsFile));
            String currentLine;

            while ((currentLine = reader.readLine()) != null) {
                String[] parts = currentLine.split(",");
                int currentID = Integer.parseInt(parts[1]);
                if (currentID == itemID) {
                    reader.close();
                    return new Item(parts[0], currentID, Integer.parseInt(parts[2]), Double.parseDouble(parts[3]), parts[4]);
                }
            }

            reader.close();
        } catch (IOException e) {
            System.out.println("Error retrieving item details: " + e.getMessage());
        }
        return null;
    }

    private void updateInventoryQuantity(String ItemsFile, int itemID, int newQuantity) {
        try {
            File inputFile = new File(ItemsFile);
            File tempFile = new File("temp.txt");

            BufferedReader reader = new BufferedReader(new FileReader(inputFile));
            BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));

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

        } catch (IOException e) {
            System.out.println("Error updating inventory quantity: " + e.getMessage());
        }
    }

 
}
