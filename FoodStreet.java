class FoodStreet {

    int streetId;
    String name;
    Stall stall;

    FoodStreet() {}

    FoodStreet(int streetId, String name, Stall stall) {
        this.streetId = streetId;
        this.name = name;
        this.stall = stall;
    }

    public void getFoodStreetDetails() {
        System.out.println("Street Id: " + streetId);
        System.out.println("Street Name: " + name);
        stall.getStallDetails();
    }

    public boolean createStall(Stall stall) {
        this.stall = stall;
        return true;
    }
}