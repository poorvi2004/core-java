class WeatherExecutorOne {
    public static void main(String[] args) {
        Weather w = new Weather();
        w.id = 1;
        w.city = "Bangalore";

        Climate c = new Climate();
        c.type = "Cool";
        c.temperature = 25;

        w.createClimate(c);
        w.getWeatherDetails();
    }
}