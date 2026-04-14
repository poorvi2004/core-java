class AnimalExecutor {
    public static void main(String[] args) {

        Animal a1 = new Animal();
        a1.id = 1;
        a1.name = "Lion";

        Animal a2 = new Animal();
        a2.id = 2;
        a2.name = "Tiger";

        Animal a3 = new Animal();
        a3.id = 3;
        a3.name = "Elephant";

        Animal a4 = new Animal();
        a4.id = 4;
        a4.name = "Leopard";

        Animal a5 = new Animal();
        a5.id = 5;
        a5.name = "Deer";

        Animal a6 = new Animal();
        a6.id = 6;
        a6.name = "Zebra";

        Animal a7 = new Animal();
        a7.id = 7;
        a7.name = "Giraffe";

        Animal a8 = new Animal();
        a8.id = 8;
        a8.name = "Monkey";

        Animal a9 = new Animal();
        a9.id = 9;
        a9.name = "Panda";

        Animal a10 = new Animal();
        a10.id = 10;
        a10.name = "Kangaroo";

        Animal a11 = new Animal();
        a11.id = 11;
        a11.name = "Wolf";

        Animal a12 = new Animal();
        a12.id = 12;
        a12.name = "Fox";

        Animal a13 = new Animal();
        a13.id = 13;
        a13.name = "Bear";

        Animal a14 = new Animal();
        a14.id = 14;
        a14.name = "Horse";

        Animal a15 = new Animal();
        a15.id = 15;
        a15.name = "Camel";

        Animal arr[] = new Animal[15];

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

        for(Animal a : arr){
            System.out.println("ID: " + a.id);
            System.out.println("Name: " + a.name);
        }
    }
}

