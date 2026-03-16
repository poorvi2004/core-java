class Zoom {

    public static void login(String emailId, String password) {
        System.out.println("Zoom login using EmailId and Password");
        System.out.println("EmailId: " + emailId);
        System.out.println("Password: " + password);
    }

    public static void login(long mobile) {
        System.out.println("Zoom login using Mobile Number");
        System.out.println("Mobile: " + mobile);
    }
}