class GardenExecutorTwo {
    public static void main(String[] args) {

        Flower f = new Flower();
        Garden g = new Garden(1, "Lalbagh", f);

        f.name = "Rose";
        f.color = "Red";

        g.createFlower(f);
        g.getGardenDetails();
    }
}