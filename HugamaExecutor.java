class HugamaExecutor{
 public static void main(String[] a){
  Hugama ref =new Hugama();
  boolean added;
  added = ref.addShow("Show1");
  System.out.println(added);
  added = ref.addShow("Show2");
  System.out.println(added);
  added = ref.addShow("Show3");
  System.out.println(added);
  added = ref.addShow("Show4");
  System.out.println(added);
  added = ref.addShow("Show5");
  System.out.println(added);
  added = ref.addShow("Show6");
  System.out.println(added);
  added = ref.addShow("Show7");
  System.out.println(added);
  added = ref.addShow("Show8");
  System.out.println(added);
  added = ref.addShow("Show9");
  System.out.println(added);
  added = ref.addShow("Show10");
  System.out.println(added);
  added = ref.addShow("Show11");
  System.out.println(added);
  added = ref.addShow("Show12");
  System.out.println(added);
  added = ref.addShow("Show13");
  System.out.println(added);
  added = ref.addShow("Show14");
  System.out.println(added);
  ref.getShow();
  boolean updated = ref.updateShow("Show1", "ShowOne");
  System.out.println(updated + " Is Updated");
  ref.getShow();
  System.out.println(ref.deleteShow("Show5"));
  System.out.println(ref.deleteShow("InvalidShow"));
  ref.getShow();
 }
}