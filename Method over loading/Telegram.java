class Telegram {

   public static void login(String username, String email) {
        System.out.println("Telegram login using Username and email");
        System.out.println("Name: " + username);
        System.out.println("Email: " + email);
    }

   public static void login(long phoneNumber) {
        System.out.println("Telegram login using Phone Number");
        System.out.println("Phone Number: " + phoneNumber);
    }
}