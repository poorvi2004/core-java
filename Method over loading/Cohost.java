class Cohost {

    public static void login(String hostName, String password) {
        System.out.println("Cohost login using Host Name and Password");
        System.out.println("Host Name: " + hostName);
        System.out.println("Password: " + password);
    }

    public static void login(long mobileNumber) {
        System.out.println("Cohost login using Mobile Number");
        System.out.println("Mobile Number: " + mobileNumber);
    }
}