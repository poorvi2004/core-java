class Slack {

    public static void login(String workspaceUser, String password) {
        System.out.println("Slack login using Workspace User and Password");
        System.out.println("User: " + workspaceUser);
        System.out.println("Password: " + password);
    }

    public static void login(long contactNumber) {
        System.out.println("Slack login using Contact Number");
        System.out.println("Contact Number: " + contactNumber);
    }
}