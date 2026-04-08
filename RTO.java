class RTO {
    
    DrivingLicence licences[] = new DrivingLicence[10];
    int index;

    public boolean createLicence(DrivingLicence licence) {
        boolean isLicenceAdded = false;

        boolean isIdValid = licence.licenceId > 0;
        boolean isPriceValid = licence.registrationFee > 0;
        boolean isNameValid = licence.applicantName != null && !licence.applicantName.isEmpty();
        boolean isVehicleValid = licence.vehicleType != null && !licence.vehicleType.isEmpty();
        boolean isStateValid = licence.issueState != null && !licence.issueState.isEmpty();

        if (isIdValid && isNameValid && isVehicleValid && isPriceValid && isStateValid) {
            if (index < licences.length) {
                licences[index++] = licence;
                isLicenceAdded = true;
            } else {
                System.out.println("Error: Database full. Cannot add " + licence.applicantName);
            }
        } else {
            System.out.println("Validation failed for ID: " + licence.licenceId);
        }

        return isLicenceAdded;
    }

    public void getLicences() {
        System.out.println(" RTO Registered Licences List ");
        for (DrivingLicence licence : licences) {
            if (licence != null) {
                System.out.println("ID: " + licence.licenceId + 
                                   "  Name: " + licence.applicantName + 
                                   "  Vehicle: " + licence.vehicleType + 
                                   " State: " + licence.issueState + 
                                   " Fee: " + licence.registrationFee);
            }
        }
    }
}