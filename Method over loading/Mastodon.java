class Mastodon {

    public static void login(String userHandle, String password) {
        System.out.println("Mastodon login using User Handle and Password");
        System.out.println("User Handle: " + userHandle);
        System.out.println("Password: " + password);
    }

    public static void login(long phone) {
        System.out.println("Mastodon login using Phone Number");
        System.out.println("Phone: " + phone);
    }
}