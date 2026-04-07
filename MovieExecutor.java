class MovieExecutor{
 public static void main(String[] a){
  Movie ref =new Movie();
  boolean added;
  added = ref.addCast("Hero");
  System.out.println(added);
  added = ref.addCast("Heroine");
  System.out.println(added);
  added = ref.addCast("Villain");
  System.out.println(added);
  added = ref.addCast("Comedian");
  System.out.println(added);
  added = ref.addCast("Support1");
  System.out.println(added);
  added = ref.addCast("Support2");
  System.out.println(added);
  added = ref.addCast("Director");
  System.out.println(added);
  added = ref.addCast("Producer");
  System.out.println(added);
  added = ref.addCast("Singer");
  System.out.println(added);
  ref.getCast();
  boolean updated = ref.updateCast("Hero", "LeadHero");
  System.out.println(updated + " Is Updated");
  ref.getCast();
  System.out.println(ref.deleteCast("Villain"));
  System.out.println(ref.deleteCast("InvalidCast"));
  ref.getCast();
 }
}