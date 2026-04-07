class TripExecutor{
 public static void main(String[] a){
  Trip ref =new Trip();
  boolean added;
  added = ref.addPlace("Goa");
  System.out.println(added);
  added = ref.addPlace("Ooty");
  System.out.println(added);
  added = ref.addPlace("Mysore");
  System.out.println(added);
  added = ref.addPlace("Delhi");
  System.out.println(added);
  added = ref.addPlace("Agra");
  System.out.println(added);
  added = ref.addPlace("Manali");
  System.out.println(added);
  added = ref.addPlace("Shimla");
  System.out.println(added);
  added = ref.addPlace("Jaipur");
  System.out.println(added);
  added = ref.addPlace("Udaipur");
  System.out.println(added);
  added = ref.addPlace("Kerala");
  System.out.println(added);
  added = ref.addPlace("Coorg");
  System.out.println(added);
  added = ref.addPlace("Andaman");
  System.out.println(added);
  added = ref.addPlace("Leh");
  System.out.println(added);
  ref.getPlace();
  boolean updated = ref.updatePlace("Goa", "GoaBeach");
  System.out.println(updated + " Is Updated");
  ref.getPlace();
  System.out.println(ref.deletePlace("Ooty"));
  System.out.println(ref.deletePlace("InvalidPlace"));
  ref.getPlace();
 }
}