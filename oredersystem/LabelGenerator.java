class LabelGenerator {
    public static void printLabel() {
        System.out.println("LabelGenerator: Printing shipping label");
        CarrierService.pickUpPackage();
    }
}