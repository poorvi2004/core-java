class GardenExecutorOne {
    public static void main(String[] args) {

        Garden g = new Garden();
        g.gardenId = 1;
        g.gardenName = "Lalbagh";

        Flower f = new Flower();
        f.name = "Rose";
        f.color = "Red";

        g.createFlower(f);
        g.getGardenDetails();
    }
}