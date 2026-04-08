class HospitalExecutor{
	
	public static void main(String[] h){
		
		String monikaSpecializations[] = {"Gynacologist", "dermatologist"};
		String shreyaSpecializations[] = {"general medicine", "dentist"};
		String varshaSpecializations[] = {"surgeon", "neurologist"};
		
		Hospital hospital = new Hospital();
		
		Doctor doctor = new Doctor();
		doctor.docId = 1;
		doctor.docName = "monika";
		doctor.designation = "chairman";
		doctor.experience = "4 years";
		doctor.fees = 1200;
		doctor.specializations = monikaSpecializations;
		
		boolean added = hospital.createDoctor(doctor);
		System.out.println(added);
		
		Doctor doctorOne = new Doctor();
		doctorOne.docId = 2;
		doctorOne.docName = "shreya";
		doctorOne.designation = "manager";
		doctorOne.experience = "5 years";
		doctorOne.fees = 1500;
		doctorOne.specializations = shreyaSpecializations;
		
		boolean added1 = hospital.createDoctor(doctorOne);
		System.out.println(added1);
		
		Doctor doctorTwo = new Doctor();
		doctorTwo.docId = 3;
		doctorTwo.docName = "varsha";
		doctorTwo.designation = "director";
		doctorTwo.experience = "3 years";
		doctorTwo.fees = 1100;
		doctorTwo.specializations = varshaSpecializations;
		
		boolean added2 = hospital.createDoctor(doctorTwo);
		System.out.println(added2);
		
		hospital.getDoctors();
		
	}
}