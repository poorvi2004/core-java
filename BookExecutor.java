class BookExecutor {
    public static void main(String[] args) {

        Book b1 = new Book();
        b1.id = 1;
        b1.name = "Java Programming";

        Book b2 = new Book();
        b2.id = 2;
        b2.name = "Data Structures";

        Book b3 = new Book();
        b3.id = 3;
        b3.name = "Operating Systems";

        Book b4 = new Book();
        b4.id = 4;
        b4.name = "Computer Networks";

        Book b5 = new Book();
        b5.id = 5;
        b5.name = "Database Systems";

        Book b6 = new Book();
        b6.id = 6;
        b6.name = "Software Engineering";

        Book b7 = new Book();
        b7.id = 7;
        b7.name = "Artificial Intelligence";

        Book b8 = new Book();
        b8.id = 8;
        b8.name = "Machine Learning";

        Book b9 = new Book();
        b9.id = 9;
        b9.name = "Cyber Security";

        Book b10 = new Book();
        b10.id = 10;
        b10.name = "Cloud Computing";

        Book b11 = new Book();
        b11.id = 11;
        b11.name = "Big Data";

        Book b12 = new Book();
        b12.id = 12;
        b12.name = "Python Programming";

        Book b13 = new Book();
        b13.id = 13;
        b13.name = "Web Development";

        Book b14 = new Book();
        b14.id = 14;
        b14.name = "Android Development";

        Book b15 = new Book();
        b15.id = 15;
        b15.name = "Data Science";

        Book arr[] = new Book[15];

        arr[0] = b1;
        arr[1] = b2;
        arr[2] = b3;
        arr[3] = b4;
        arr[4] = b5;
        arr[5] = b6;
        arr[6] = b7;
        arr[7] = b8;
        arr[8] = b9;
        arr[9] = b10;
        arr[10] = b11;
        arr[11] = b12;
        arr[12] = b13;
        arr[13] = b14;
        arr[14] = b15;

        for(Book b : arr){
            System.out.println("ID: " + b.id);
            System.out.println("Name: " + b.name);
        }
    }
}

