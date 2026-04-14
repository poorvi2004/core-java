class SpaceAgencyExecutor {

    public static void main(String[] args) {

        SpaceAgency s1 = new SpaceAgency();
        s1.id = 1;
        s1.name = "NASA";

        SpaceAgency s2 = new SpaceAgency();
        s2.id = 2;
        s2.name = "ISRO";

        SpaceAgency s3 = new SpaceAgency();
        s3.id = 3;
        s3.name = "ESA";

        SpaceAgency s4 = new SpaceAgency();
        s4.id = 4;
        s4.name = "JAXA";

        SpaceAgency s5 = new SpaceAgency();
        s5.id = 5;
        s5.name = "Roscosmos";

        SpaceAgency s6 = new SpaceAgency();
        s6.id = 6;
        s6.name = "CNSA";

        SpaceAgency s7 = new SpaceAgency();
        s7.id = 7;
        s7.name = "CSA";

        SpaceAgency s8 = new SpaceAgency();
        s8.id = 8;
        s8.name = "DLR";

        SpaceAgency s9 = new SpaceAgency();
        s9.id = 9;
        s9.name = "CNES";

        SpaceAgency s10 = new SpaceAgency();
        s10.id = 10;
        s10.name = "ASI";

        SpaceAgency s11 = new SpaceAgency();
        s11.id = 11;
        s11.name = "UKSA";

        SpaceAgency s12 = new SpaceAgency();
        s12.id = 12;
        s12.name = "AEB";

        SpaceAgency s13 = new SpaceAgency();
        s13.id = 13;
        s13.name = "SUPARCO";

        SpaceAgency s14 = new SpaceAgency();
        s14.id = 14;
        s14.name = "KARI";

        SpaceAgency s15 = new SpaceAgency();
        s15.id = 15;
        s15.name = "CONAE";

        SpaceAgency arr[] = new SpaceAgency();

        arr = s1;
        arr = s2;
        arr = s3;
        arr = s4;
        arr = s5;
        arr = s6;
        arr = s7;
        arr = s8;
        arr = s9;
        arr = s10;
        arr = s11;
        arr = s12;
        arr = s13;
        arr = s14;
        arr = s15;

        for (SpaceAgency s : arr) {

            System.out.println("ID: " + s.id);
            System.out.println("Name: " + s.name);
        }
    }
}
