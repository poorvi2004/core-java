class Substack {

    public static void login(String newsletterName, String password) {
        System.out.println("Substack login using Newsletter Name and Password");
        System.out.println("Newsletter Name: " + newsletterName);
        System.out.println("Password: " + password);
    }

    public static void login(long phoneNumber) {
        System.out.println("Substack login using Phone Number");
        System.out.println("Phone Number: " + phoneNumber);
    }
}