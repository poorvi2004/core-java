class DigitalzoneExecutor{
 public static void main(String[] a){
  Digitalzone ref =new Digitalzone();
  boolean added;
  added = ref.addLaptop("Dell");
  System.out.println(added);
  added = ref.addLaptop("HP");
  System.out.println(added);
  added = ref.addLaptop("Lenovo");
  System.out.println(added);
  added = ref.addLaptop("Asus");
  System.out.println(added);
  added = ref.addLaptop("Acer");
  System.out.println(added);
  added = ref.addLaptop("Apple");
  System.out.println(added);
  added = ref.addLaptop("MSI");
  System.out.println(added);
  added = ref.addLaptop("Samsung");
  System.out.println(added);
  ref.getLaptop();
  boolean updated = ref.updateLaptop("Dell", "Dell XPS");
  System.out.println(updated + " Is Updated");
  ref.getLaptop();
  System.out.println(ref.deleteLaptop("Asus"));
  System.out.println(ref.deleteLaptop("InvalidLaptop"));
  ref.getLaptop();
 }
}