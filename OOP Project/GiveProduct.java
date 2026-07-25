public class GiveProduct extends Product {
    private String giverName;
    private String giverContact;

    public GiveProduct(String name, String giverName, String giverContact) {
        super(name);
        this.giverName = giverName;
        this.giverContact = giverContact;
    }

    @Override
    public String getProductDetails() {
        return "Giver Name: " + giverName + ", Giver Contact: " + giverContact;
    }

    @Override
    public String toFileString() {
        return "give," + getName() + "," + giverName + "," + giverContact;
    }
}
