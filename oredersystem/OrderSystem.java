class OrderSystem {
    public static void takeOrder() {
        System.out.println("OrderSystem: Taking customer order");
        InventoryCheck.validate();
    }
}