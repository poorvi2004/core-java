class District {
    public static void run() {
        System.out.println("District: Managing district operations");
        District.taxing();
    }

    public static void taxing() {
        System.out.println("District: Taxing citizens");
        District.measure();
    }

    public static void measure() {
        System.out.println("District: Measuring tax data");
        District.collect();
    }

    public static void collect() {
        System.out.println("District: Collecting taxes");
        District.revenue();
    }

    public static void revenue() {
        System.out.println("District: Calculating revenue");
        District.budget();
    }
	public static void budget() {
        System.out.println("District: Preparing budget");
    }
}