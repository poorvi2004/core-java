class Bank {
    int bankId;
    String bankName;
    String branch;
    String ifscCode;
    String city;
    AccountHolder accountHolder;

    public void getBankDetails() {
        System.out.println("the bank Id is " + bankId);
        System.out.println("the bank Name is " + bankName);
        System.out.println("the bank branch is " + branch);
        System.out.println("the bank ifscCode is " + ifscCode);
        System.out.println("the bank city is " + city);
        accountHolder.getAccountHolderDetails();
    }
}
