class Messenger {

    public static void login(String userName, String password) {
        System.out.println("Messenger login using Username and Password");
        System.out.println("Username: " + userName);
        System.out.println("Password: " + password);
    }

    public static void login(long phoneNumber) {
        System.out.println("Messenger login using Phone Number");
        System.out.println("Phone Number: " + phoneNumber);
    }
}