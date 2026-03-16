class Amino {

    public static void login(String profileName, String password) {
        System.out.println("Amino login using Profile Name and Password");
        System.out.println("Profile Name: " + profileName);
        System.out.println("Password: " + password);
    }

    public static void login(long contactNumber) {
        System.out.println("Amino login using Contact Number");
        System.out.println("Contact Number: " + contactNumber);
    }
}