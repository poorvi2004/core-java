class DispatchVehicle {
    public static void outOfDelivery() {
        System.out.println("DispatchVehicle: Package out for delivery");
        DeliveryAgent.reachDoorStep();
    }
}
