class Meetup {

    public static void login(String memberName, String password) {
        System.out.println("Meetup login using Member Name and Password");
        System.out.println("Member Name: " + memberName);
        System.out.println("Password: " + password);
    }

    public static void login(long contactNumber) {
        System.out.println("Meetup login using Contact Number");
        System.out.println("Contact Number: " + contactNumber);
    }
}