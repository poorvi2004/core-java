class IceCreamExecutorTwo {
    public static void main(String[] args) {

        Flavour f = new Flavour();
        IceCream i = new IceCream(1, "Amul", f);

        f.name = "Chocolate";
        f.price = 50;

        i.createFlavour(f);
        i.getIceCreamDetails();
    }
}