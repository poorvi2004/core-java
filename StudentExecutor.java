class StudentExecutor {
    public static void main(String[] args) {

        Student s1 = new Student();
        s1.id = 1;
        s1.name = "Asha";

        Student s2 = new Student();
        s2.id = 2;
        s2.name = "Ravi";

        Student s3 = new Student();
        s3.id = 3;
        s3.name = "Kiran";

        Student s4 = new Student();
        s4.id = 4;
        s4.name = "Neha";

        Student s5 = new Student();
        s5.id = 5;
        s5.name = "Rahul";

        Student s6 = new Student();
        s6.id = 6;
        s6.name = "Sneha";

        Student s7 = new Student();
        s7.id = 7;
        s7.name = "Arjun";

        Student s8 = new Student();
        s8.id = 8;
        s8.name = "Divya";

        Student s9 = new Student();
        s9.id = 9;
        s9.name = "Manoj";

        Student s10 = new Student();
        s10.id = 10;
        s10.name = "Pooja";

        Student s11 = new Student();
        s11.id = 11;
        s11.name = "Ramesh";

        Student s12 = new Student();
        s12.id = 12;
        s12.name = "Sita";

        Student s13 = new Student();
        s13.id = 13;
        s13.name = "Anil";

        Student s14 = new Student();
        s14.id = 14;
        s14.name = "Geeta";

        Student s15 = new Student();
        s15.id = 15;
        s15.name = "Vikas";

        

        Student arr[] = new Student[15];

        arr[0]=s1;
		arr[1]=s2; 
		arr[2]=s3; 
		arr[3]=s4; 
		arr[4]=s5;
        arr[5]=s6; 
		arr[6]=s7; 
		arr[7]=s8; 
		arr[8]=s9; 
		arr[9]=s10;
        arr[10]=s11; 
		arr[11]=s12; 
		arr[12]=s13; 
		arr[13]=s14; 
		arr[14]=s15;
        

        for(Student s:arr){

            System.out.println("ID: "+s.id); 
			System.out.println("Name: "+s.name);
            /*System.out.println("ID: "+s2.id); 
			System.out.println("Name: "+s2.name);
            System.out.println("ID: "+s3.id); 
			System.out.println("Name: "+s3.name);
            System.out.println("ID: "+s4.id);
			System.out.println("Name: "+s4.name);
            System.out.println("ID: "+s5.id); 
			System.out.println("Name: "+s5.name);
            System.out.println("ID: "+s6.id); 
			System.out.println("Name: "+s6.name);
            System.out.println("ID: "+s7.id); 
			System.out.println("Name: "+s7.name);
            System.out.println("ID: "+s8.id); 
			System.out.println("Name: "+s8.name);
            System.out.println("ID: "+s9.id); 
			System.out.println("Name: "+s9.name);
            System.out.println("ID: "+s10.id); 
			System.out.println("Name: "+s10.name);
            System.out.println("ID: "+s11.id); 
			System.out.println("Name: "+s11.name);
            System.out.println("ID: "+s12.id); 
			System.out.println("Name: "+s12.name);
            System.out.println("ID: "+s13.id); 
			System.out.println("Name: "+s13.name);
            System.out.println("ID: "+s14.id); 
			System.out.println("Name: "+s14.name);
            System.out.println("ID: "+s15.id); 
			);*/
        }
    }
}