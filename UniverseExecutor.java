class UniverseExecutor{
 public static void main(String[] a){
  Universe ref =new Universe();
  boolean added;
  added = ref.addGalaxy("MilkyWay");
  System.out.println(added);
  added = ref.addGalaxy("Andromeda");
  System.out.println(added);
  added = ref.addGalaxy("Triangulum");
  System.out.println(added);
  added = ref.addGalaxy("Whirlpool");
  System.out.println(added);
  added = ref.addGalaxy("Sombrero");
  System.out.println(added);
  added = ref.addGalaxy("Pinwheel");
  System.out.println(added);
  added = ref.addGalaxy("Cartwheel");
  System.out.println(added);
  added = ref.addGalaxy("BlackEye");
  System.out.println(added);
  added = ref.addGalaxy("Sunflower");
  System.out.println(added);
  added = ref.addGalaxy("Cigar");
  System.out.println(added);
  added = ref.addGalaxy("Messier87");
  System.out.println(added);
  ref.getGalaxy();
  boolean updated = ref.updateGalaxy("MilkyWay", "MilkyWayGalaxy");
  System.out.println(updated + " Is Updated");
  ref.getGalaxy();
  System.out.println(ref.deleteGalaxy("Sombrero"));
  System.out.println(ref.deleteGalaxy("InvalidGalaxy"));
  ref.getGalaxy();
 }
}