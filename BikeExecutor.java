class BikeExecutor {

    public static void main(String[] args) {

        Bike b1 = new Bike();
        b1.id = 1;
        b1.name = "Hayabusa";

        Bike b2 = new Bike();
        b2.id = 2;
        b2.name = "Ninja H2";

        Bike b3 = new Bike();
        b3.id = 3;
        b3.name = "Royal Enfield";

        Bike b4 = new Bike();
        b4.id = 4;
        b4.name = "Ducati Panigale";

        Bike b5 = new Bike();
        b5.id = 5;
        b5.name = "Harley Davidson";

        Bike b6 = new Bike();
        b6.id = 6;
        b6.name = "BMW S1000RR";

        Bike b7 = new Bike();
        b7.id = 7;
        b7.name = "Yamaha R1";

        Bike b8 = new Bike();
        b8.id = 8;
        b8.name = "KTM Duke";

        Bike b9 = new Bike();
        b9.id = 9;
        b9.name = "Pulsar NS200";

        Bike b10 = new Bike();
        b10.id = 10;
        b10.name = "Apache RR310";

        Bike b11 = new Bike();
        b11.id = 11;
        b11.name = "Triumph Rocket 3";

        Bike b12 = new Bike();
        b12.id = 12;
        b12.name = "Honda CBR";

        Bike b13 = new Bike();
        b13.id = 13;
        b13.name = "Suzuki Gixxer";

        Bike b14 = new Bike();
        b14.id = 14;
        b14.name = "MV Agusta F4";

        Bike b15 = new Bike();
        b15.id = 15;
        b15.name = "Aprilia RSV4";

        Bike arr[15] = new Bike;

        arr[0] = b1;
        arr[1] = b2;
        arr[2] = b3;
        arr[3] = b4;
        arr [4]= b5;
        arr[5] = b6;
        arr[6] = b7;
        arr[7] = b8;
        arr[8] = b9;
        arr[9] = b10;
        arr[10] = b11;
        arr [11]= b12;
        arr [12]= b13;
        arr [13]= b14;
        arr [14]= b15;

        for (Bike b : arr) {

            System.out.println("ID: " + b.id);
            System.out.println("Name: " + b.name);
        }
    }
}