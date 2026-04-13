class MapExecutorOne {
    public static void main(String[] args) {
        Map m = new Map();
        m.mapId = 1;
        m.mapType = "Google";

        Location l = new Location();
        l.placeName = "Bangalore";
        l.country = "India";

        m.createLocation(l);
        m.getMapDetails();
    }
}