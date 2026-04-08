public class WebSiteExecutor {
    public static void main(String[] args) {
        WebSite site = new WebSite();

        CustomerAccount c1 = new CustomerAccount();
        c1.accountId = 1; 
		c1.userName = "AlphaUser"; 
		c1.email = "alpha@web.com"; 
		c1.planType = "Premium"; 
		c1.balance = 50.0;
        site.createAccount(c1);

        CustomerAccount c2 = new CustomerAccount();
        c2.accountId = 2; 
		c2.userName = "BetaTester"; 
		c2.email = "beta@web.com"; 
		c2.planType = "Free"; 
		c2.balance = 0.0;
        site.createAccount(c2);

        CustomerAccount c3 = new CustomerAccount();
        c3.accountId = 3; 
		c3.userName = "GammaRay"; 
		c3.email = "gamma@web.com"; 
		c3.planType = "Enterprise"; 
		c3.balance = 500.0;
        site.createAccount(c3);

        CustomerAccount c4 = new CustomerAccount();
        c4.accountId = 4;
		c4.userName = "DeltaFly"; 
		c4.email = "delta@web.com"; 
		c4.planType = "Free"; 
		c4.balance = 5.0;
        site.createAccount(c4);

        CustomerAccount c5 = new CustomerAccount();
        c5.accountId = 5; 
		c5.userName = "Epsilon01"; 
		c5.email = "eps@web.com"; 
		c5.planType = "Premium"; 
		c5.balance = 25.0;
        site.createAccount(c5);

        CustomerAccount c6 = new CustomerAccount();
        c6.accountId = 6; 
		c6.userName = "ZetaMax"; 
		c6.email = "zeta@web.com"; 
		c6.planType = "Free";
		c6.balance = 0.0;
        site.createAccount(c6);

        CustomerAccount c7 = new CustomerAccount();
        c7.accountId = 7; 
		c7.userName = "EtaPrime"; 
		c7.email = "eta@web.com"; 
		c7.planType = "Enterprise"; 
		c7.balance = 1000.0;
        site.createAccount(c7);

        CustomerAccount c8 = new CustomerAccount();
        c8.accountId = 8; 
		c8.userName = "ThetaWave"; 
		c8.email = "theta@web.com"; 
		c8.planType = "Premium"; 
		c8.balance = 75.0;
        site.createAccount(c8);

        CustomerAccount c9 = new CustomerAccount();
        c9.accountId = 9; 
		c9.userName = "IotaSmall"; 
		c9.email = "iota@web.com"; 
		c9.planType = "Free"; 
		c9.balance = 2.0;
        site.createAccount(c9);

        CustomerAccount c10 = new CustomerAccount();
        c10.accountId = 10; 
		c10.userName = "KappaKing"; 
		c10.email = "kappa@web.com"; 
		c10.planType = "Premium"; 
		c10.balance = 120.0;
        site.createAccount(c10);

        CustomerAccount c11 = new CustomerAccount();
        c11.accountId = 11; 
		c11.userName = "LambdaDev"; 
		c11.email = "lambda@web.com"; 
		c11.planType = "Enterprise"; 
		c11.balance = 250.0;
        site.createAccount(c11);

        CustomerAccount c12 = new CustomerAccount();
        c12.accountId = 12; 
		c12.userName = "MuMusic"; 
		c12.email = "mu@web.com"; 
		c12.planType = "Free"; 
		c12.balance = 0.0;
        site.createAccount(c12);

        CustomerAccount c13 = new CustomerAccount();
        c13.accountId = 13; 
		c13.userName = "NuNode"; 
		c13.email = "nu@web.com"; 
		c13.planType = "Premium"; 
		c13.balance = 45.0;
        site.createAccount(c13);

        CustomerAccount c14 = new CustomerAccount();
        c14.accountId = 14; 
		c14.userName = "XiExtreme";
		c14.email = "xi@web.com"; 
		c14.planType = "Free"; 
		c14.balance = 10.0;
        site.createAccount(c14);

        CustomerAccount c15 = new CustomerAccount();
        c15.accountId = 15; 
		c15.userName = "Omicron9"; 
		c15.email = "om@web.com"; 
		c15.planType = "Premium"; 
		c15.balance = 85.0;
        site.createAccount(c15);

        site.getAccounts();
    }
}