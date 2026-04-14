class ProductExecutor {
    public static void main(String[] args) {

        Product p1 = new Product();
        p1.id = 1;
        p1.name = "Smart TV";

        Product p2 = new Product();
        p2.id = 2;
        p2.name = "Refrigerator";

        Product p3 = new Product();
        p3.id = 3;
        p3.name = "Washing Machine";

        Product p4 = new Product();
        p4.id = 4;
        p4.name = "Air Conditioner";

        Product p5 = new Product();
        p5.id = 5;
        p5.name = "Microwave Oven";

        Product p6 = new Product();
        p6.id = 6;
        p6.name = "Laptop";

        Product p7 = new Product();
        p7.id = 7;
        p7.name = "Mobile Phone";

        Product p8 = new Product();
        p8.id = 8;
        p8.name = "Tablet";

        Product p9 = new Product();
        p9.id = 9;
        p9.name = "Smart Watch";

        Product p10 = new Product();
        p10.id = 10;
        p10.name = "Headphones";

        Product p11 = new Product();
        p11.id = 11;
        p11.name = "Speaker";

        Product p12 = new Product();
        p12.id = 12;
        p12.name = "Camera";

        Product p13 = new Product();
        p13.id = 13;
        p13.name = "Printer";

        Product p14 = new Product();
        p14.id = 14;
        p14.name = "Router";

        Product p15 = new Product();
        p15.id = 15;
        p15.name = "Power Bank";

        Product arr[] = new Product[15];

        arr[0] = p1;
        arr[1] = p2;
        arr[2] = p3;
        arr[3] = p4;
        arr[4] = p5;
        arr[5] = p6;
        arr[6] = p7;
        arr[7] = p8;
        arr[8] = p9;
        arr[9] = p10;
        arr[10] = p11;
        arr[11] = p12;
        arr[12] = p13;
        arr[13] = p14;
        arr[14] = p15;

        for(Product p : arr){
            System.out.println("ID: " + p.id);
            System.out.println("Name: " + p.name);
        }
    }
}

