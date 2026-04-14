class LaptopExecutor {
    public static void main(String[] args) {

        Laptop l1 = new Laptop();
        l1.id = 1;
        l1.name = "Dell XPS";

        Laptop l2 = new Laptop();
        l2.id = 2;
        l2.name = "MacBook Air";

        Laptop l3 = new Laptop();
        l3.id = 3;
        l3.name = "HP Pavilion";

        Laptop l4 = new Laptop();
        l4.id = 4;
        l4.name = "Lenovo ThinkPad";

        Laptop l5 = new Laptop();
        l5.id = 5;
        l5.name = "Asus ZenBook";

        Laptop l6 = new Laptop();
        l6.id = 6;
        l6.name = "Acer Aspire";

        Laptop l7 = new Laptop();
        l7.id = 7;
        l7.name = "MSI Gaming";

        Laptop l8 = new Laptop();
        l8.id = 8;
        l8.name = "Razer Blade";

        Laptop l9 = new Laptop();
        l9.id = 9;
        l9.name = "Samsung Galaxy Book";

        Laptop l10 = new Laptop();
        l10.id = 10;
        l10.name = "LG Gram";

        Laptop l11 = new Laptop();
        l11.id = 11;
        l11.name = "Huawei MateBook";

        Laptop l12 = new Laptop();
        l12.id = 12;
        l12.name = "Microsoft Surface";

        Laptop l13 = new Laptop();
        l13.id = 13;
        l13.name = "Alienware";

        Laptop l14 = new Laptop();
        l14.id = 14;
        l14.name = "Toshiba Dynabook";

        Laptop l15 = new Laptop();
        l15.id = 15;
        l15.name = "Sony Vaio";

        Laptop arr[] = new Laptop[15];

        arr[0] = l1;
        arr[1] = l2;
        arr[2] = l3;
        arr[3] = l4;
        arr[4] = l5;
        arr[5] = l6;
        arr[6] = l7;
        arr[7] = l8;
        arr[8] = l9;
        arr[9] = l10;
        arr[10] = l11;
        arr[11] = l12;
        arr[12] = l13;
        arr[13] = l14;
        arr[14] = l15;

        for(Laptop l : arr){
            System.out.println("ID: " + l.id);
            System.out.println("Name: " + l.name);
        }
    }
}

