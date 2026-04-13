class GardenExecutor {
    public static void main(String[] args) {

        Garden g = new Garden();
        g.gardenId = 1;
        g.gardenName = "Lalbagh";

        Flower f = new Flower();
        f.name = "Rose";
        f.color = "Red";

        g.flower = f;
        g.getGardenDetails();
    }
}