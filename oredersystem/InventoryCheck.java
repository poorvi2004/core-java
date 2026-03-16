class InventoryCheck {
    public static void validate() {
        System.out.println("InventoryCheck: Validating item availability");
        WareHouse.fetchFromAisle();
    }
}