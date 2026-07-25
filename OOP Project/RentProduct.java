class RentProduct extends Product {
    private String renterName;
    private String renterContact;

    public RentProduct(String name, String renterName, String renterContact) {
        super(name);
        this.renterName = renterName;
        this.renterContact = renterContact;
    }

    @Override
    public String getProductDetails() {
        return "Renter Name: " + renterName + ", Renter Contact: " + renterContact;
    }

    @Override
    public String toFileString() {
        return "rent," + getName() + "," + renterName + "," + renterContact;
    }
}
