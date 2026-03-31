class Fan {
    int fanId;
    String fanName;
    String brand;
    int speed;
    String color;
    Capacitor capacitor;

    public void getFanDetails() {
        System.out.println("the fan Id is " + fanId);
        System.out.println("the fan Name is " + fanName);
        System.out.println("the fan brand is " + brand);
        System.out.println("the fan speed is " + speed);
        System.out.println("the fan color is " + color);
        capacitor.getCapacitorDetails();
    }
}