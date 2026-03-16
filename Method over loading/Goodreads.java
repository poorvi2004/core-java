class Goodreads {

    public static void login(String readerName, String password) {
        System.out.println("Goodreads login using Reader Name and Password");
        System.out.println("Reader Name: " + readerName);
        System.out.println("Password: " + password);
    }

    public static void login(long phoneNumber) {
        System.out.println("Goodreads login using Phone Number");
        System.out.println("Phone Number: " + phoneNumber);
    }
}