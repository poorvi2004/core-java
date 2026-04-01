class Capacitor {
    int capacitorId;
    String type;
    double capacitance;
    String voltage;
    String manufacturer;

    public void getCapacitorDetails() {
        System.out.println("the capacitor Id is " + capacitorId);
        System.out.println("the capacitor type is " + type);
        System.out.println("the capacitor capacitance is " + capacitance);
        System.out.println("the capacitor voltage is " + voltage);
        System.out.println("the capacitor manufacturer is " + manufacturer);
    }
}