class SalonExecutor{
 public static void main(String[] a){
  Salon ref =new Salon();
  boolean added;
  added = ref.addService("Haircut");
  System.out.println(added);
  added = ref.addService("Shave");
  System.out.println(added);
  added = ref.addService("Facial");
  System.out.println(added);
  added = ref.addService("Massage");
  System.out.println(added);
  added = ref.addService("Spa");
  System.out.println(added);
  added = ref.addService("Coloring");
  System.out.println(added);
  added = ref.addService("Styling");
  System.out.println(added);
  ref.getService();
  boolean updated = ref.updateService("Haircut", "HairTrimming");
  System.out.println(updated + " Is Updated");
  ref.getService();
  System.out.println(ref.deleteService("Spa"));
  System.out.println(ref.deleteService("InvalidService"));
  ref.getService();
 }
}