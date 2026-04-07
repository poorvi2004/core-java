class PoliceStationExecutor{
 public static void main(String[] a){
  PoliceStation ref =new PoliceStation();
  boolean added;
  added = ref.addCase("Theft");
  System.out.println(added);
  added = ref.addCase("Murder");
  System.out.println(added);
  added = ref.addCase("Robbery");
  System.out.println(added);
  added = ref.addCase("Fraud");
  System.out.println(added);
  added = ref.addCase("CyberCrime");
  System.out.println(added);
  added = ref.addCase("Kidnap");
  System.out.println(added);
  added = ref.addCase("Assault");
  System.out.println(added);
  added = ref.addCase("Drugs");
  System.out.println(added);
  added = ref.addCase("Smuggling");
  System.out.println(added);
  added = ref.addCase("Arson");
  System.out.println(added);
  added = ref.addCase("Forgery");
  System.out.println(added);
  added = ref.addCase("Burglary");
  System.out.println(added);
  added = ref.addCase("Hacking");
  System.out.println(added);
  added = ref.addCase("Riot");
  System.out.println(added);
  added = ref.addCase("Extortion");
  System.out.println(added);
  added = ref.addCase("Abuse");
  System.out.println(added);
  ref.getCase();
  boolean updated = ref.updateCase("Theft", "PettyTheft");
  System.out.println(updated + " Is Updated");
  ref.getCase();
  System.out.println(ref.deleteCase("Fraud"));
  System.out.println(ref.deleteCase("InvalidCase"));
  ref.getCase();
 }
}