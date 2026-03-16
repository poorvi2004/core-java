/*class FaceBook{
public static void login(String name,String email){
System.out.println("the login method is start");
}
public static void login(long mobileNumber){
}
}*/

class FaceBook {

    public static void login(String name, String email) {
        System.out.println("Login using Name and Email");
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
    }

    public static void login(long mobileNumber) {
        System.out.println("Login using Mobile Number");
        System.out.println("Mobile Number: " + mobileNumber);
    }
}

