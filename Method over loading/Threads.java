class Threads {

    public static void login(String userName, String pass) {
        System.out.println("Threads login using Username and Password");
        System.out.println("Username: " + userName);
        System.out.println("Password: " + pass);
    }

    public static void login(long mobile) {
        System.out.println("Threads login using Mobile Number");
        System.out.println("Mobile: " + mobile);
    }
}