class Tagged {

    public static void login(String username, String password) {
        System.out.println("Tagged login using Username and Password");
        System.out.println("Username: " + username);
        System.out.println("Password: " + password);
    }

    public static void login(long phoneNumber) {
        System.out.println("Tagged login using Phone Number");
        System.out.println("Phone Number: " + phoneNumber);
    }
}