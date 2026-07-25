import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

class Order {
    private String customerName;
    private int productId;
    private double productPrice;
    private int productQuantity;
    private double bill;


    public Order(String customerName, int productId, double productPrice, int productQuantity) {

        this.setCustomerName(customerName);
        this.setProductId(productId);
        this.setProductPrice(productPrice);
        this.setProductQuantity(productQuantity);
    }




    public String getCustomerName() {
        return customerName;
    }

    public int getProductId() {
        return productId;
    }

    public double getProductPrice() {
        return productPrice;
    }

    public int getProductQuantity() {
        return productQuantity;
    }

    public double getBill() {

        return this.productPrice*this.productQuantity;
    }


    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public void setProductPrice(double productPrice) {
        this.productPrice = productPrice;
    }

    public void setProductQuantity(int productQuantity) {
        this.productQuantity = productQuantity;
    }

    public void setBill(double bill) {
        this.bill = bill;
    }
}


public class Test {
   public void customer(){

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