class WeChat {

    public static void login(String emailId, String password) {
        System.out.println("WeChat login using Email and Password");
        System.out.println("Email: " + emailId);
        System.out.println("Password: " + password);
    }

    public static void login(long phone) {
        System.out.println("WeChat login using Phone Number");
        System.out.println("Phone: " + phone);
    }
}