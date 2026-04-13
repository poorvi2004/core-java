class Garden {

    int gardenId;
    String gardenName;
    Flower flower;

    Garden() {}

    Garden(int gardenId, String gardenName, Flower flower) {
        this.gardenId = gardenId;
        this.gardenName = gardenName;
        this.flower = flower;
    }

    public void getGardenDetails() {
        System.out.println("Garden Id: " + gardenId);
        System.out.println("Garden Name: " + gardenName);
        flower.getFlowerDetails();
    }

    public boolean createFlower(Flower flower) {
        this.flower = flower;
        return true;
    }
}