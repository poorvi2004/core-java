class FreeBusExecutorTwo {
    public static void main(String[] args) {

        Aadhaar a = new Aadhaar();
        FreeBusTravel f = new FreeBusTravel(1, "Free Bus", a);

        a.number = 123456789012L;
        a.name = "Poorvi";

        f.createAadhaar(a);
        f.getDetails();
    }
}