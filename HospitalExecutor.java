class HospitalExecutor {
    public static void main(String[] args) {

        Hospital h1 = new Hospital();
        h1.id = 1;
        h1.name = "Apollo Hospital";

        Hospital h2 = new Hospital();
        h2.id = 2;
        h2.name = "Fortis Hospital";

        Hospital h3 = new Hospital();
        h3.id = 3;
        h3.name = "Manipal Hospital";

        Hospital h4 = new Hospital();
        h4.id = 4;
        h4.name = "Columbia Asia";

        Hospital h5 = new Hospital();
        h5.id = 5;
        h5.name = "Narayana Health";

        Hospital h6 = new Hospital();
        h6.id = 6;
        h6.name = "Sakra Hospital";

        Hospital h7 = new Hospital();
        h7.id = 7;
        h7.name = "Aster Hospital";

        Hospital h8 = new Hospital();
        h8.id = 8;
        h8.name = "Rainbow Hospital";

        Hospital h9 = new Hospital();
        h9.id = 9;
        h9.name = "KIMS Hospital";

        Hospital h10 = new Hospital();
        h10.id = 10;
        h10.name = "Global Hospital";

        Hospital h11 = new Hospital();
        h11.id = 11;
        h11.name = "Care Hospital";

        Hospital h12 = new Hospital();
        h12.id = 12;
        h12.name = "Max Hospital";

        Hospital h13 = new Hospital();
        h13.id = 13;
        h13.name = "Medanta";

        Hospital h14 = new Hospital();
        h14.id = 14;
        h14.name = "AIIMS";

        Hospital h15 = new Hospital();
        h15.id = 15;
        h15.name = "Yashoda Hospital";

        Hospital arr[] = new Hospital[15];

        arr[0] = h1;
        arr[1] = h2;
        arr[2] = h3;
        arr[3] = h4;
        arr[4] = h5;
        arr[5] = h6;
        arr[6] = h7;
        arr[7] = h8;
        arr[8] = h9;
        arr[9] = h10;
        arr[10] = h11;
        arr[11] = h12;
        arr[12] = h13;
        arr[13] = h14;
        arr[14] = h15;

        for(Hospital h : arr){
            System.out.println("ID: " + h.id);
            System.out.println("Name: " + h.name);
        }
    }
}

