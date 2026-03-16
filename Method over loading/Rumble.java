class Rumble {

    public static void login(String channelName, String password) {
        System.out.println("Rumble login using Channel Name and Password");
        System.out.println("Channel Name: " + channelName);
        System.out.println("Password: " + password);
    }

    public static void login(long phoneNumber) {
        System.out.println("Rumble login using Phone Number");
        System.out.println("Phone Number: " + phoneNumber);
    }
}