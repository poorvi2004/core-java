class Patreon {

    public static void login(String creatorName, String password) {
        System.out.println("Patreon login using Creator Name and Password");
        System.out.println("Creator Name: " + creatorName);
        System.out.println("Password: " + password);
    }

    public static void login(long mobileNumber) {
        System.out.println("Patreon login using Mobile Number");
        System.out.println("Mobile Number: " + mobileNumber);
    }
}