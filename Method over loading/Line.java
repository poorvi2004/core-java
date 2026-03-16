class Line {

    public static void login(String email, String password) {
        System.out.println("Line login using Email and Password");
        System.out.println("Email: " + email);
        System.out.println("Password: " + password);
    }

    public static void login(long phoneNumber) {
        System.out.println("Line login using Phone Number");
        System.out.println("Phone Number: " + phoneNumber);
    }
}