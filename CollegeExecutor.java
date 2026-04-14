class CollegeExecutor {
    public static void main(String[] args) {

        College c1 = new College();
        c1.id = 1;
        c1.name = "IIT Delhi";

        College c2 = new College();
        c2.id = 2;
        c2.name = "IIT Bombay";

        College c3 = new College();
        c3.id = 3;
        c3.name = "NIT Trichy";

        College c4 = new College();
        c4.id = 4;
        c4.name = "NIT Surathkal";

        College c5 = new College();
        c5.id = 5;
        c5.name = "BITS Pilani";

        College c6 = new College();
        c6.id = 6;
        c6.name = "VIT Vellore";

        College c7 = new College();
        c7.id = 7;
        c7.name = "SRM University";

        College c8 = new College();
        c8.id = 8;
        c8.name = "Manipal Institute";

        College c9 = new College();
        c9.id = 9;
        c9.name = "RV College";

        College c10 = new College();
        c10.id = 10;
        c10.name = "PES University";

        College c11 = new College();
        c11.id = 11;
        c11.name = "MS Ramaiah";

        College c12 = new College();
        c12.id = 12;
        c12.name = "Dayananda Sagar";

        College c13 = new College();
        c13.id = 13;
        c13.name = "Christ University";

        College c14 = new College();
        c14.id = 14;
        c14.name = "Jain University";

        College c15 = new College();
        c15.id = 15;
        c15.name = "Amity University";

        College arr[] = new College[15];

        arr[0] = c1;
        arr[1] = c2;
        arr[2] = c3;
        arr[3] = c4;
        arr[4] = c5;
        arr[5] = c6;
        arr[6] = c7;
        arr[7] = c8;
        arr[8] = c9;
        arr[9] = c10;
        arr[10] = c11;
        arr[11] = c12;
        arr[12] = c13;
        arr[13] = c14;
        arr[14] = c15;

        for(College c : arr){
            System.out.println("ID: " + c.id);
            System.out.println("Name: " + c.name);
        }
    }
}

