class DiscordCommunity {

    public static void login(String communityUser, String password) {
        System.out.println("DiscordCommunity login using Community User and Password");
        System.out.println("Community User: " + communityUser);
        System.out.println("Password: " + password);
    }

    public static void login(long phoneNumber) {
        System.out.println("DiscordCommunity login using Phone Number");
        System.out.println("Phone Number: " + phoneNumber);
    }
}