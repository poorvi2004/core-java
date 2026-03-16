class Strava {

    public static void login(String athleteName, String password) {
        System.out.println("Strava login using Athlete Name and Password");
        System.out.println("Athlete Name: " + athleteName);
        System.out.println("Password: " + password);
    }

    public static void login(long mobileNumber) {
        System.out.println("Strava login using Mobile Number");
        System.out.println("Mobile Number: " + mobileNumber);
    }
}