class Crop {

    int cropId;
    String cropName;
    Season season;

    Crop() {}

    Crop(int cropId, String cropName, Season season) {
        this.cropId = cropId;
        this.cropName = cropName;
    }

    public void getCropDetails() {
        System.out.println("Crop Id: " + cropId);
        System.out.println("Crop Name: " + cropName);
        season.getSeasonDetails();
    }

    public boolean createSeason(Season season) {
        this.season = season;
        return true;
    }
}