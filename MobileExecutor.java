class MobileExecutor {
    public static void main(String[] args) {

        Mobile m1 = new Mobile();
        m1.id = 1;
        m1.name = "iPhone 15";

        Mobile m2 = new Mobile();
        m2.id = 2;
        m2.name = "Samsung Galaxy S23";

        Mobile m3 = new Mobile();
        m3.id = 3;
        m3.name = "OnePlus 11";

        Mobile m4 = new Mobile();
        m4.id = 4;
        m4.name = "Google Pixel 8";

        Mobile m5 = new Mobile();
        m5.id = 5;
        m5.name = "Redmi Note 12";

        Mobile m6 = new Mobile();
        m6.id = 6;
        m6.name = "Realme Narzo";

        Mobile m7 = new Mobile();
        m7.id = 7;
        m7.name = "Vivo V27";

        Mobile m8 = new Mobile();
        m8.id = 8;
        m8.name = "Oppo Reno";

        Mobile m9 = new Mobile();
        m9.id = 9;
        m9.name = "Motorola Edge";

        Mobile m10 = new Mobile();
        m10.id = 10;
        m10.name = "Nokia G42";

        Mobile m11 = new Mobile();
        m11.id = 11;
        m11.name = "iQOO Neo";

        Mobile m12 = new Mobile();
        m12.id = 12;
        m12.name = "Asus ROG Phone";

        Mobile m13 = new Mobile();
        m13.id = 13;
        m13.name = "Sony Xperia";

        Mobile m14 = new Mobile();
        m14.id = 14;
        m14.name = "Honor Magic";

        Mobile m15 = new Mobile();
        m15.id = 15;
        m15.name = "Infinix Zero";

        Mobile arr[] = new Mobile[15];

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

        for(Mobile m : arr){
            System.out.println("ID: " + m.id);
            System.out.println("Name: " + m.name);
        }
    }
}

