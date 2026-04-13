class FoodStreetExecutorOne {
    public static void main(String[] args) {

        FoodStreet f = new FoodStreet();
        f.streetId = 1;
        f.name = "VV Puram";

        Stall s = new Stall();
        s.stallName = "Dosa Stall";
        s.foodType = "South Indian";

        f.createStall(s);
        f.getFoodStreetDetails();
    }
}