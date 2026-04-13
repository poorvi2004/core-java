class Map {

    int mapId;
    String mapType;
    Location location;

    Map() {}

    Map(int mapId, String mapType, Location location) {
        this.mapId = mapId;
        this.mapType = mapType;
        this.location = location;
    }

    public void getMapDetails() {
        System.out.println("Map Id: " + mapId);
        System.out.println("Map Type: " + mapType);
        location.getLocationDetails();
    }

    public boolean createLocation(Location location) {
        this.location = location;
        return true;
    }
}