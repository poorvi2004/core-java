class Flickr {

    public static void login(String emailId, String password) {
        System.out.println("Flickr login using EmailId and Password");
        System.out.println("EmailId: " + emailId);
        System.out.println("Password: " + password);
    }

    public static void login(long phoneNumber) {
        System.out.println("Flickr login using Phone Number");
        System.out.println("Phone Number: " + phoneNumber);
    }
}