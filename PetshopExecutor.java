class PetshopExecutor{
 public static void main(String[] a){
  Petshop ref =new Petshop();
  boolean added;
  added = ref.addAccessory("Leash");
  System.out.println(added);
  added = ref.addAccessory("Collar");
  System.out.println(added);
  added = ref.addAccessory("Bowl");
  System.out.println(added);
  added = ref.addAccessory("Bed");
  System.out.println(added);
  added = ref.addAccessory("Toy");
  System.out.println(added);
  added = ref.addAccessory("Shampoo");
  System.out.println(added);
  added = ref.addAccessory("Brush");
  System.out.println(added);
  added = ref.addAccessory("Food");
  System.out.println(added);
  added = ref.addAccessory("Treat");
  System.out.println(added);
  added = ref.addAccessory("Carrier");
  System.out.println(added);
  added = ref.addAccessory("Cage");
  System.out.println(added);
  added = ref.addAccessory("Mat");
  System.out.println(added);
  added = ref.addAccessory("Clothes");
  System.out.println(added);
  added = ref.addAccessory("Shoes");
  System.out.println(added);
  added = ref.addAccessory("Tag");
  System.out.println(added);
  added = ref.addAccessory("Bottle");
  System.out.println(added);
  ref.getAccessory();
  boolean updated = ref.updateAccessory("Leash", "Dog Leash");
  System.out.println(updated + " Is Updated");
  ref.getAccessory();
  System.out.println(ref.deleteAccessory("Toy"));
  System.out.println(ref.deleteAccessory("InvalidAccessory"));
  ref.getAccessory();
 }
}