class Kick {

    public static void login(String streamerName, String password) {
        System.out.println("Kick login using Streamer Name and Password");
        System.out.println("Streamer Name: " + streamerName);
        System.out.println("Password: " + password);
    }

    public static void login(long mobileNumber) {
        System.out.println("Kick login using Mobile Number");
        System.out.println("Mobile Number: " + mobileNumber);
    }
}