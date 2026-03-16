class GoogleChat {

    public static void login(String email, String password) {
        System.out.println("GoogleChat login using Email and Password");
        System.out.println("Email: " + email);
        System.out.println("Password: " + password);
    }

    public static void login(long mobileNumber) {
        System.out.println("GoogleChat login using Mobile Number");
        System.out.println("Mobile Number: " + mobileNumber);
    }
}