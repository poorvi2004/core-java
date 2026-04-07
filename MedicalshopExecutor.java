class MedicalshopExecutor{
 public static void main(String[] a){
  Medicalshop ref =new Medicalshop();
  boolean added;
  added = ref.addMedicine("Paracetamol");
  System.out.println(added);
  added = ref.addMedicine("Ibuprofen");
  System.out.println(added);
  added = ref.addMedicine("Aspirin");
  System.out.println(added);
  added = ref.addMedicine("Dolo");
  System.out.println(added);
  added = ref.addMedicine("Crocin");
  System.out.println(added);
  added = ref.addMedicine("Cetrizine");
  System.out.println(added);
  added = ref.addMedicine("Azithromycin");
  System.out.println(added);
  added = ref.addMedicine("Amoxicillin");
  System.out.println(added);
  added = ref.addMedicine("Metformin");
  System.out.println(added);
  added = ref.addMedicine("Insulin");
  System.out.println(added);
  ref.getMedicine();
  boolean updated = ref.updateMedicine("Paracetamol", "Paracetamol 500mg");
  System.out.println(updated + " Is Updated");
  ref.getMedicine();
  System.out.println(ref.deleteMedicine("Dolo"));
  System.out.println(ref.deleteMedicine("InvalidMedicine"));
  ref.getMedicine();
 }
}