class AppExecutor {
    public static void main(String[] args) {

        App a1 = new App();
        a1.id = 1;
        a1.name = "WhatsApp";

        App a2 = new App();
        a2.id = 2;
        a2.name = "Instagram";

        App a3 = new App();
        a3.id = 3;
        a3.name = "Facebook";

        App a4 = new App();
        a4.id = 4;
        a4.name = "Twitter";

        App a5 = new App();
        a5.id = 5;
        a5.name = "Snapchat";

        App a6 = new App();
        a6.id = 6;
        a6.name = "YouTube";

        App a7 = new App();
        a7.id = 7;
        a7.name = "Netflix";

        App a8 = new App();
        a8.id = 8;
        a8.name = "Amazon";

        App a9 = new App();
        a9.id = 9;
        a9.name = "Flipkart";

        App a10 = new App();
        a10.id = 10;
        a10.name = "Spotify";

        App a11 = new App();
        a11.id = 11;
        a11.name = "Telegram";

        App a12 = new App();
        a12.id = 12;
        a12.name = "LinkedIn";

        App a13 = new App();
        a13.id = 13;
        a13.name = "Google Maps";

        App a14 = new App();
        a14.id = 14;
        a14.name = "Gmail";

        App a15 = new App();
        a15.id = 15;
        a15.name = "Zoom";

        App arr[] = new App[15];

        arr[0] = a1;
        arr[1] = a2;
        arr[2] = a3;
        arr[3] = a4;
        arr[4] = a5;
        arr[5] = a6;
        arr[6] = a7;
        arr[7] = a8;
        arr[8] = a9;
        arr[9] = a10;
        arr[10] = a11;
        arr[11] = a12;
        arr[12] = a13;
        arr[13] = a14;
        arr[14] = a15;

        for(App a : arr){
            System.out.println("ID: " + a.id);
            System.out.println("Name: " + a.name);
        }
    }
}

