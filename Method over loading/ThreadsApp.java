class ThreadsApp {

    public static void login(String userName, String password) {
        System.out.println("ThreadsApp login using Username and Password");
        System.out.println("Username: " + userName);
        System.out.println("Password: " + password);
    }

    public static void login(long mobileNumber) {
        System.out.println("ThreadsApp login using Mobile Number");
        System.out.println("Mobile Number: " + mobileNumber);
    }
}