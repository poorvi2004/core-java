class CityExecutor {
    public static void main(String[] args) {

        City c1 = new City();
        c1.id = 1;
        c1.name = "Bangalore";

        City c2 = new City();
        c2.id = 2;
        c2.name = "Mumbai";

        City c3 = new City();
        c3.id = 3;
        c3.name = "Delhi";

        City c4 = new City();
        c4.id = 4;
        c4.name = "Chennai";

        City c5 = new City();
        c5.id = 5;
        c5.name = "Hyderabad";

        City c6 = new City();
        c6.id = 6;
        c6.name = "Kolkata";

        City c7 = new City();
        c7.id = 7;
        c7.name = "Pune";

        City c8 = new City();
        c8.id = 8;
        c8.name = "Jaipur";

        City c9 = new City();
        c9.id = 9;
        c9.name = "Ahmedabad";

        City c10 = new City();
        c10.id = 10;
        c10.name = "Mysore";

        City c11 = new City();
        c11.id = 11;
        c11.name = "Goa";

        City c12 = new City();
        c12.id = 12;
        c12.name = "Surat";

        City c13 = new City();
        c13.id = 13;
        c13.name = "Nagpur";

        City c14 = new City();
        c14.id = 14;
        c14.name = "Lucknow";

        City c15 = new City();
        c15.id = 15;
        c15.name = "Bhopal";

        City arr[] = new City[15];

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

        for(City c : arr){
            System.out.println("ID: " + c.id);
            System.out.println("Name: " + c.name);
        }
    }
}

