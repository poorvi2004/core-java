class FreeBusExecutorOne {
    public static void main(String[] args) {

        FreeBusTravel f = new FreeBusTravel();
        f.id = 1;
        f.schemeName = "Free Bus";

        Aadhaar a = new Aadhaar();
        a.number = 123456789012L;
        a.name = "Poorvi";

        f.createAadhaar(a);
        f.getDetails();
    }
}