class SouthIndiaExecutor{
 public static void main(String[] a){
  SouthIndia ref =new SouthIndia();
  boolean added;
  added = ref.addAirport("BLR");
  System.out.println(added);
  added = ref.addAirport("MAA");
  System.out.println(added);
  added = ref.addAirport("HYD");
  System.out.println(added);
  added = ref.addAirport("COK");
  System.out.println(added);
  added = ref.addAirport("TRV");
  System.out.println(added);
  added = ref.addAirport("IXE");
  System.out.println(added);
  added = ref.addAirport("IXM");
  System.out.println(added);
  added = ref.addAirport("VGA");
  System.out.println(added);
  added = ref.addAirport("CJB");
  System.out.println(added);
  ref.getAirport();
  boolean updated = ref.updateAirport("BLR", "BLR Airport");
  System.out.println(updated + " Is Updated");
  ref.getAirport();
  System.out.println(ref.deleteAirport("HYD"));
  System.out.println(ref.deleteAirport("InvalidAirport"));
  ref.getAirport();
 }
}