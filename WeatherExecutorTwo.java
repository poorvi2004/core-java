class WeatherExecutorTwo {
    public static void main(String[] args) {
        Climate c = new Climate();
        Weather w = new Weather(1, "Bangalore", c);

        c.type = "Cool";
        c.temperature = 25;

        w.createClimate(c);
        w.getWeatherDetails();
    }
}