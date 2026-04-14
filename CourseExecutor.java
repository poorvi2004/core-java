class CourseExecutor {
    public static void main(String[] args) {

        Course c1 = new Course();
        c1.id = 1;
        c1.name = "Java Full Stack";

        Course c2 = new Course();
        c2.id = 2;
        c2.name = "Python Programming";

        Course c3 = new Course();
        c3.id = 3;
        c3.name = "Data Science";

        Course c4 = new Course();
        c4.id = 4;
        c4.name = "Machine Learning";

        Course c5 = new Course();
        c5.id = 5;
        c5.name = "Artificial Intelligence";

        Course c6 = new Course();
        c6.id = 6;
        c6.name = "Web Development";

        Course c7 = new Course();
        c7.id = 7;
        c7.name = "Android Development";

        Course c8 = new Course();
        c8.id = 8;
        c8.name = "Cloud Computing";

        Course c9 = new Course();
        c9.id = 9;
        c9.name = "Cyber Security";

        Course c10 = new Course();
        c10.id = 10;
        c10.name = "DevOps";

        Course c11 = new Course();
        c11.id = 11;
        c11.name = "Blockchain";

        Course c12 = new Course();
        c12.id = 12;
        c12.name = "UI UX Design";

        Course c13 = new Course();
        c13.id = 13;
        c13.name = "Game Development";

        Course c14 = new Course();
        c14.id = 14;
        c14.name = "Data Analytics";

        Course c15 = new Course();
        c15.id = 15;
        c15.name = "Software Testing";

        Course arr[] = new Course[15];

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

        for(Course c : arr){
            System.out.println("ID: " + c.id);
            System.out.println("Name: " + c.name);
        }
    }
}

