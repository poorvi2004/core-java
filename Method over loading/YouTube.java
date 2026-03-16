class YouTube {

   public static void login(String username, String password) {
        System.out.println("YouTube login using Username and Password");
        System.out.println("Name: " + username);
        System.out.println("Password: " + password);
    }

   public static void login(long phoneNumber) {
        System.out.println("YouTube login using Phone Number");
        System.out.println("Phone Number: " + phoneNumber);
    }
}