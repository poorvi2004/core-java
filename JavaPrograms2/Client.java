class Client {
    int clientId;
    String clientName;
    String company;
    String projectName;
    double budget;
    public void getClientDetails() {
        System.out.println("the client Id is " + clientId);
        System.out.println("the client Name is " + clientName);
        System.out.println("the client company is " + company);
        System.out.println("the client projectName is " + projectName);
        System.out.println("the client budget is " + budget);
    }
}