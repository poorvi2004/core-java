class WebSite {
    CustomerAccount accounts[] = new CustomerAccount[15];
    int index;

    public boolean createAccount(CustomerAccount account) {
        boolean isAccountCreated = false;

        boolean isIdValid = false;
        boolean isUserValid = false;
        boolean isEmailValid = false;
        boolean isPlanValid = false;
        boolean isBalanceValid = false;

        if (account.accountId > 0) {
            isIdValid = true;
        } else {
            System.out.println("ID " + account.accountId + " not valid");
        }

        if (account.userName != null && !account.userName.isEmpty()) {
            isUserValid = true;
        } else {
            System.out.println("Username not valid");
        }

        if (account.email != null && account.email.contains("@")) {
            isEmailValid = true;
        } else {
            System.out.println("Email " + account.email + " not valid");
        }

        if (account.planType != null && !account.planType.isEmpty()) {
            isPlanValid = true;
        } else {
            System.out.println("Plan Type not valid");
        }

        if (account.balance >= 0) {
            isBalanceValid = true;
        } else {
            System.out.println("Balance cannot be negative");
        }

        // Final Addition
        if (isIdValid && isUserValid && isEmailValid && isPlanValid && isBalanceValid) {
            if (index < accounts.length) {
                accounts[index++] = account;
                isAccountCreated = true;
            } else {
                System.out.println("Server Full: Cannot add more accounts.");
            }
        }

        return isAccountCreated;
    }

    public void getAccounts() {
        System.out.println("\n WebSite Registered Accounts ");
        for (CustomerAccount account : accounts) {
            if (account != null) {
                System.out.println("Account ID: " + account.accountId);
                System.out.println("Username:   " + account.userName);
                System.out.println("Email:      " + account.email);
                System.out.println("Plan:       " + account.planType);
                System.out.println("Balance:    $" + account.balance);
            }
        }
    }
}