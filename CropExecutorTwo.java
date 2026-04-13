class CropExecutorTwo {
    public static void main(String[] args) {

        Season s = new Season();
        Crop c = new Crop(1, "Rice", s);

        s.name = "Kharif";
        s.duration = 120;

        c.createSeason(s);
        c.getCropDetails();
    }
}