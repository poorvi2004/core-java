class TeacherExecutor {
    public static void main(String[] args) {

        Teacher t1 = new Teacher();
        t1.id = 1;
        t1.name = "Mr. Sharma";

        Teacher t2 = new Teacher();
        t2.id = 2;
        t2.name = "Ms. Rao";

        Teacher t3 = new Teacher();
        t3.id = 3;
        t3.name = "Mr. Verma";

        Teacher t4 = new Teacher();
        t4.id = 4;
        t4.name = "Ms. Iyer";

        Teacher t5 = new Teacher();
        t5.id = 5;
        t5.name = "Mr. Reddy";

        Teacher t6 = new Teacher();
        t6.id = 6;
        t6.name = "Ms. Gupta";

        Teacher t7 = new Teacher();
        t7.id = 7;
        t7.name = "Mr. Khan";

        Teacher t8 = new Teacher();
        t8.id = 8;
        t8.name = "Ms. Nair";

        Teacher t9 = new Teacher();
        t9.id = 9;
        t9.name = "Mr. Das";

        Teacher t10 = new Teacher();
        t10.id = 10;
        t10.name = "Ms. Singh";

        Teacher t11 = new Teacher();
        t11.id = 11;
        t11.name = "Mr. Patel";

        Teacher t12 = new Teacher();
        t12.id = 12;
        t12.name = "Ms. Mehta";

        Teacher t13 = new Teacher();
        t13.id = 13;
        t13.name = "Mr. Joshi";

        Teacher t14 = new Teacher();
        t14.id = 14;
        t14.name = "Ms. Kapoor";

        Teacher t15 = new Teacher();
        t15.id = 15;
        t15.name = "Mr. Nair";

        Teacher arr[] = new Teacher[15];

        arr[0] = t1;
        arr[1] = t2;
        arr[2] = t3;
        arr[3] = t4;
        arr[4] = t5;
        arr[5] = t6;
        arr[6] = t7;
        arr[7] = t8;
        arr[8] = t9;
        arr[9] = t10;
        arr[10] = t11;
        arr[11] = t12;
        arr[12] = t13;
        arr[13] = t14;
        arr[14] = t15;

        for(Teacher t : arr){
            System.out.println("ID: " + t.id);
            System.out.println("Name: " + t.name);
        }
    }
}

