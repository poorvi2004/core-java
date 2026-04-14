class BankExecutor {
    public static void main(String[] args) {

        Bank b1 = new Bank();
        b1.id = 1;
        b1.name = "State Bank of India";

        Bank b2 = new Bank();
        b2.id = 2;
        b2.name = "HDFC Bank";

        Bank b3 = new Bank();
        b3.id = 3;
        b3.name = "ICICI Bank";

        Bank b4 = new Bank();
        b4.id = 4;
        b4.name = "Axis Bank";

        Bank b5 = new Bank();
        b5.id = 5;
        b5.name = "Kotak Mahindra Bank";

        Bank b6 = new Bank();
        b6.id = 6;
        b6.name = "Punjab National Bank";

        Bank b7 = new Bank();
        b7.id = 7;
        b7.name = "Bank of Baroda";

        Bank b8 = new Bank();
        b8.id = 8;
        b8.name = "Canara Bank";

        Bank b9 = new Bank();
        b9.id = 9;
        b9.name = "Union Bank";

        Bank b10 = new Bank();
        b10.id = 10;
        b10.name = "IndusInd Bank";

        Bank b11 = new Bank();
        b11.id = 11;
        b11.name = "Yes Bank";

        Bank b12 = new Bank();
        b12.id = 12;
        b12.name = "IDBI Bank";

        Bank b13 = new Bank();
        b13.id = 13;
        b13.name = "UCO Bank";

        Bank b14 = new Bank();
        b14.id = 14;
        b14.name = "Indian Bank";

        Bank b15 = new Bank();
        b15.id = 15;
        b15.name = "Central Bank of India";

        Bank arr[] = new Bank[15];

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

        for(Bank b : arr){
            System.out.println("ID: " + b.id);
            System.out.println("Name: " + b.name);
        }
    }
}

