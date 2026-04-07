class OlympicExecutor{
 public static void main(String[] a){
  Olympic ref =new Olympic();
  boolean added;
  added = ref.addSport("Cricket");
  System.out.println(added);
  added = ref.addSport("Football");
  System.out.println(added);
  added = ref.addSport("Hockey");
  System.out.println(added);
  added = ref.addSport("Tennis");
  System.out.println(added);
  added = ref.addSport("Badminton");
  System.out.println(added);
  added = ref.addSport("Boxing");
  System.out.println(added);
  added = ref.addSport("Wrestling");
  System.out.println(added);
  added = ref.addSport("Athletics");
  System.out.println(added);
  added = ref.addSport("Swimming");
  System.out.println(added);
  added = ref.addSport("Shooting");
  System.out.println(added);
  added = ref.addSport("Cycling");
  System.out.println(added);
  ref.getSport();
  boolean updated = ref.updateSport("Cricket", "T20Cricket");
  System.out.println(updated + " Is Updated");
  ref.getSport();
  System.out.println(ref.deleteSport("Boxing"));
  System.out.println(ref.deleteSport("InvalidSport"));
  ref.getSport();
 }
}