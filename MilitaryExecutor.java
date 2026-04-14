class MilitaryExecutor {

    public static void main(String[] args) {

        Military m1 = new Military();
        m1.id = 1;
        m1.name = "Army";

        Military m2 = new Military();
        m2.id = 2;
        m2.name = "Navy";

        Military m3 = new Military();
        m3.id = 3;
        m3.name = "Air Force";

        Military m4 = new Military();
        m4.id = 4;
        m4.name = "Coast Guard";

        Military m5 = new Military();
        m5.id = 5;
        m5.name = "Para SF";

        Military m6 = new Military();
        m6.id = 6;
        m6.name = "NSG";

        Military m7 = new Military();
        m7.id = 7;
        m7.name = "BSF";

        Military m8 = new Military();
        m8.id = 8;
        m8.name = "CRPF";

        Military m9 = new Military();
        m9.id = 9;
        m9.name = "ITBP";

        Military m10 = new Military();
        m10.id = 10;
        m10.name = "CISF";

        Military m11 = new Military();
        m11.id = 11;
        m11.name = "Assam Rifles";

        Military m12 = new Military();
        m12.id = 12;
        m12.name = "Territorial Army";

        Military m13 = new Military();
        m13.id = 13;
        m13.name = "SPG";

        Military m14 = new Military();
        m14.id = 14;
        m14.name = "Ghatak Force";

        Military m15 = new Military();
        m15.id = 15;
        m15.name = "MARCOS";

        

        Military arr[] = new Military[20];

        arr[0] = m1;
        arr[1] = m2;
        arr[2] = m3;
        arr[3] = m4;
        arr[4] = m5;
        arr[5] = m6;
        arr[6] = m7;
        arr[7] = m8;
        arr[8] = m9;
        arr[9] = m10;
        arr[10] = m11;
        arr[11] = m12;
        arr[12] = m13;
        arr[13] = m14;
        arr[14] = m15;
        

        for (Military m : arr) {

            System.out.println("ID: " + m1.id);
            System.out.println("Name: " + m1.name);

            System.out.println("ID: " + m2.id);
            System.out.println("Name: " + m2.name);

            System.out.println("ID: " + m3.id);
            System.out.println("Name: " + m3.name);

            System.out.println("ID: " + m4.id);
            System.out.println("Name: " + m4.name);

            System.out.println("ID: " + m5.id);
            System.out.println("Name: " + m5.name);

            System.out.println("ID: " + m6.id);
            System.out.println("Name: " + m6.name);

            System.out.println("ID: " + m7.id);
            System.out.println("Name: " + m7.name);

            System.out.println("ID: " + m8.id);
            System.out.println("Name: " + m8.name);

            System.out.println("ID: " + m9.id);
            System.out.println("Name: " + m9.name);

            System.out.println("ID: " + m10.id);
            System.out.println("Name: " + m10.name);

            System.out.println("ID: " + m11.id);
            System.out.println("Name: " + m11.name);

            System.out.println("ID: " + m12.id);
            System.out.println("Name: " + m12.name);

            System.out.println("ID: " + m13.id);
            System.out.println("Name: " + m13.name);

            System.out.println("ID: " + m14.id);
            System.out.println("Name: " + m14.name);

            System.out.println("ID: " + m15.id);
            System.out.println("Name: " + m15.name);

            
        }
    }
}