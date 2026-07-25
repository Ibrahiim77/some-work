abstract class Product {
    private String name;

    public Product(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract String getProductDetails();

    public abstract String toFileString();
}

