class FoodStreetExecutorTwo {
    public static void main(String[] args) {

        Stall s = new Stall();
        FoodStreet f = new FoodStreet(1, "VV Puram", s);

        s.stallName = "Dosa Stall";
        s.foodType = "South Indian";

        f.createStall(s);
        f.getFoodStreetDetails();
    }
}