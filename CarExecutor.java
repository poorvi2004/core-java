class CarExecutor {
    public static void main(String[] args) {

        Car c1 = new Car(); 
        c1.id = 1; 
        c1.name = "BMW";

        Car c2 = new Car(); 
        c2.id = 2; 
        c2.name = "Audi";

        Car c3 = new Car();
        c3.id = 3;
        c3.name = "Tesla";

        Car c4 = new Car();
        c4.id = 4; 
        c4.name = "Ford";

        Car c5 = new Car(); 
        c5.id = 5; 
        c5.name = "Honda";

        Car c6 = new Car(); 
        c6.id = 6; 
        c6.name = "Hyundai";

        Car c7 = new Car(); 
        c7.id = 7; 
        c7.name = "Kia";

        Car c8 = new Car(); 
        c8.id = 8; 
        c8.name = "Suzuki";

        Car c9 = new Car();
        c9.id = 9; 
        c9.name = "Mahindra";

        Car c10 = new Car(); 
        c10.id = 10; 
        c10.name = "Toyota";

        Car c11 = new Car(); 
        c11.id = 11; 
        c11.name = "Jeep";

        Car c12 = new Car(); 
        c12.id = 12; 
        c12.name = "Volvo";

        Car c13 = new Car();
        c13.id = 13;
        c13.name = "Skoda";

        Car c14 = new Car(); 
        c14.id = 14; 
        c14.name = "Nissan";

        Car c15 = new Car();
        c15.id = 15; 
        c15.name = "Renault";

        Car arr[] = new Car[15];

        arr[0]=c1; 
        arr[1]=c2; 
        arr[2]=c3; 
        arr[3]=c4; 
        arr[4]=c5;
        arr[5]=c6; 
        arr[6]=c7; 
        arr[7]=c8; 
        arr[8]=c9; 
        arr[9]=c10;
        arr[10]=c11; 
        arr[11]=c12; 
        arr[12]=c13; 
        arr[13]=c14; 
        arr[14]=c15;

        for(Car c : arr){
            System.out.println("ID: " + c.id); 
            System.out.println("Name: " + c.name);
        }
    }
}

