class CropExecutor {
    public static void main(String[] args) {

        Crop c = new Crop();
        c.cropId = 1;
        c.cropName = "Rice";

        Season s = new Season();
        s.name = "Kharif";
        s.duration = 120;

        c.season = s;
        c.getCropDetails();
    }
}