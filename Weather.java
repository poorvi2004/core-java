class Weather {

    int id;
    String city;
    Climate climate;

    Weather() {}

    Weather(int id, String city, Climate climate) {
        this.id = id;
        this.city = city;
    }

    public void getWeatherDetails() {
        System.out.println("Weather Id: " + id);
        System.out.println("City: " + city);
        climate.getClimateDetails();
    }

    public boolean createClimate(Climate climate) {
        this.climate = climate;
        return true;
    }
}