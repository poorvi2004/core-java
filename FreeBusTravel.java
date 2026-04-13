class FreeBusTravel {

    int id;
    String schemeName;
    Aadhaar aadhaar;

    FreeBusTravel() {}

    FreeBusTravel(int id, String schemeName, Aadhaar aadhaar) {
        this.id = id;
        this.schemeName = schemeName;
    }

    public void getDetails() {
        System.out.println("Scheme Id: " + id);
        System.out.println("Scheme Name: " + schemeName);
        aadhaar.getAadhaarDetails();
    }

    public boolean createAadhaar(Aadhaar aadhaar) {
        this.aadhaar = aadhaar;
        return true;
    }
}