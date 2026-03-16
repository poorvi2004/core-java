class Untappd {

    public static void login(String beerLover, String password) {
        System.out.println("Untappd login using Username and Password");
        System.out.println("Username: " + beerLover);
        System.out.println("Password: " + password);
    }

    public static void login(long contactNumber) {
        System.out.println("Untappd login using Contact Number");
        System.out.println("Contact Number: " + contactNumber);
    }
}