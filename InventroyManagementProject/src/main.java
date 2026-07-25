import java.io.*;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AdminLogin aLogin = new AdminLogin();


        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Username: ");
        String username = scanner.nextLine();
        System.out.println("Enter Password: ");
        String password = scanner.nextLine();

        if (aLogin.login(username, password)) {
            System.out.println("Login successful.");

            String ItemsFile = "inventory.txt";
            try {
                File file = new File(ItemsFile);
                if (!file.exists()) {
                    file.createNewFile();
                }


                System.out.println("Choose an option:");
                System.out.println("1. Access Inventory");
                System.out.println("2. Customer Order");
                System.out.println("5. Exit");

                int choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1:
                        while (true) {
                            Item item = new Item();
                            System.out.println("Choose an option:");
                            System.out.println("1. Add Item");
                            System.out.println("2. Update Quantity");
                            System.out.println("3. Update Price");
                            System.out.println("4. Display Item Details");
                            System.out.println("5. Exit");

                            choice = sc.nextInt();
                            sc.nextLine();

                            switch (choice) {

                                case 1:
                                    item.addItem(ItemsFile, sc);
                                    break;
                                case 2:
                                    item.updateQuantity(ItemsFile, sc);
                                    break;
                                case 3:
                                    item.updatePrice(ItemsFile, sc);
                                    break;
                                case 4:
                                    item.displayItemDetails(ItemsFile, sc);
                                    break;
                                case 5:
                                    System.out.println("Exiting...");
                                    System.exit(0);
                                default:
                                    System.out.println("Invalid option, please choose again.");
                            }
                        }
                    case 2:

                        String OrdersFile = "orders.txt";


                        try {
                            File ordFile = new File(OrdersFile);
                            if (!file.exists()) {
                                file.createNewFile();
                            }

                            CustomerOrderProcess orderProcessor = new CustomerOrderProcess();

                            while (true) {
                                System.out.println("Choose an option:");
                                System.out.println("1. Place Order");
                                System.out.println("2. Exit");

                                choice = sc.nextInt();
                                sc.nextLine();

                                switch (choice) {
                                    case 1:
                                        orderProcessor.placeOrder(ItemsFile, OrdersFile, sc);
                                        break;
                                    case 2:
                                        System.out.println("Exiting...");
                                        System.exit(0);
                                    default:
                                        System.out.println("Invalid option, please choose again.");
                                }
                            }
                        } catch (IOException e) {
                            System.out.println("An error occurred.");
                            e.printStackTrace();
                        }
                        break;

                    case 5:
                        System.out.println("Exiting...");
                        System.exit(0);
                    default:
                        System.out.println("Invalid option, please choose again.");
                }


            } catch (IOException e) {
                System.out.println("An error occurred.");
                e.printStackTrace();
            }


        } else {
            System.out.println("Access denied. Invalid username or password.");
        }


    }
}
