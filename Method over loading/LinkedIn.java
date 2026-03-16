class LinkedIn {

   public static void login(String username, String password,String email) {
        System.out.println("LinkedIn login using Username , Password and email");
        System.out.println("Name: " + username);
        System.out.println("Password: " + password);
		System.out.println("Email:" + email);
    }

   public static void login(long phoneNumber) {
        System.out.println("LinkedIn login using Phone Number");
        System.out.println("Phone Number: " + phoneNumber);
    }
}