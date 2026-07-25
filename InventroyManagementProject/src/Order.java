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
       return this.customerName;
    }
 
    public int getProductId() {
       return this.productId;
    }
 
    public double getProductPrice() {
       return this.productPrice;
    }
 
    public int getProductQuantity() {
       return this.productQuantity;
    }
 
    public double getBill() {
       return this.productPrice * (double)this.productQuantity;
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
 