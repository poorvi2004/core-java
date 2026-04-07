class ShowroomExecutor{
 public static void main(String[] a){
  Showroom ref =new Showroom();
  boolean added;
  added = ref.addManager("Raj");
  System.out.println(added);
  added = ref.addManager("Ravi");
  System.out.println(added);
  added = ref.addManager("Kiran");
  System.out.println(added);
  added = ref.addManager("Amit");
  System.out.println(added);
  added = ref.addManager("Suresh");
  System.out.println(added);
  added = ref.addManager("Mahesh");
  System.out.println(added);
  added = ref.addManager("Anil");
  System.out.println(added);
  added = ref.addManager("Vijay");
  System.out.println(added);
  ref.getManager();
  boolean updated = ref.updateManager("Raj", "RajKumar");
  System.out.println(updated + " Is Updated");
  ref.getManager();
  System.out.println(ref.deleteManager("Kiran"));
  System.out.println(ref.deleteManager("InvalidManager"));
  ref.getManager();
 }
}