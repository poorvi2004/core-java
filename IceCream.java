class IceCream {

    int id;
    String brand;
    Flavour flavour;

    IceCream() {}

    IceCream(int id, String brand, Flavour flavour) {
        this.id = id;
        this.brand = brand;
    }

    public void getIceCreamDetails() {
        System.out.println("IceCream Id: " + id);
        System.out.println("Brand: " + brand);
        flavour.getFlavourDetails();
    }

    public boolean createFlavour(Flavour flavour) {
        this.flavour = flavour;
        return true;
    }
}