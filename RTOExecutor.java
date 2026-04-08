class RTOExecutor {

    public static void main(String[] args) {

        RTO rto = new RTO();

        DrivingLicence l1 = new DrivingLicence();
        l1.licenceId = 1001; 
		l1.applicantName = "Rahul Sharma"; 
		l1.vehicleType = "Two Wheeler"; 
		l1.issueState = "Karnataka"; 
		l1.registrationFee = 1500;
        rto.createLicence(l1);

        DrivingLicence l2 = new DrivingLicence();
        l2.licenceId = 1002; 
		l2.applicantName = "Amit Kumar"; 
		l2.vehicleType = "Four Wheeler"; 
		l2.issueState = "Maharashtra"; 
		l2.registrationFee = 3500;
        rto.createLicence(l2);

        DrivingLicence l3 = new DrivingLicence();
        l3.licenceId = 1003; 
		l3.applicantName = "Sneha Patil";
		l3.vehicleType = "Heavy Vehicle";
		l3.issueState = "Gujarat"; 
		l3.registrationFee = 5000;
        rto.createLicence(l3);

        DrivingLicence l4 = new DrivingLicence();
        l4.licenceId = 1004;
		l4.applicantName = "Priya Das"; 
		l4.vehicleType = "Two Wheeler"; 
		l4.issueState = "West Bengal"; 
		l4.registrationFee = 1200;
        rto.createLicence(l4);

        DrivingLicence l5 = new DrivingLicence();
        l5.licenceId = 1005; 
		l5.applicantName = "Vikram Singh"; 
		l5.vehicleType = "Four Wheeler"; 
		l5.issueState = "Rajasthan"; 
		l5.registrationFee = 3800;
        rto.createLicence(l5);

        DrivingLicence l6 = new DrivingLicence();
        l6.licenceId = 1006; 
		l6.applicantName = "Ananya Iyer";
		l6.vehicleType = "Two Wheeler"; 
		l6.issueState = "Tamil Nadu"; 
		l6.registrationFee = 1600;
        rto.createLicence(l6);

        DrivingLicence l7 = new DrivingLicence();
        l7.licenceId = 1007; 
		l7.applicantName = "Arjun Reddy";
		l7.vehicleType = "Four Wheeler"; 
		l7.issueState = "Telangana"; 
		l7.registrationFee = 4000;
        rto.createLicence(l7);

        
        DrivingLicence l8 = new DrivingLicence();
        l8.licenceId = 1008; 
		l8.applicantName = "Kavita Nair"; 
		l8.vehicleType = "Two Wheeler"; 
		l8.issueState = "Kerala"; 
		l8.registrationFee = 1400;
        rto.createLicence(l8);

        DrivingLicence l9 = new DrivingLicence();
        l9.licenceId = 1009; 
		l9.applicantName = "Suresh Raina"; 
		l9.vehicleType = "Heavy Vehicle"; 
		l9.issueState = "Uttar Pradesh"; 
		l9.registrationFee = 5500;
        rto.createLicence(l9);

        DrivingLicence l10 = new DrivingLicence();
        l10.licenceId = 1010; 
		l10.applicantName = "Megha Gupta"; 
		l10.vehicleType = "Four Wheeler"; 
		l10.issueState = "Delhi"; 
		l10.registrationFee = 4200;
        rto.createLicence(l10);

        rto.getLicences();
    }
}