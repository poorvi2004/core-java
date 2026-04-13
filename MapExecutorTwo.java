class MapExecutorTwo {
    public static void main(String[] args) {
        Location l = new Location();
        Map m = new Map(1, "Google", l);

        l.placeName = "Bangalore";
        l.country = "India";

        m.createLocation(l);
        m.getMapDetails();
    }
}