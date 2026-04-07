class MaggiExecutor{
 public static void main(String[] a){
  Maggi ref =new Maggi();
  boolean added;
  added = ref.addIngredient("Noodles");
  System.out.println(added);
  added = ref.addIngredient("Masala");
  System.out.println(added);
  added = ref.addIngredient("Salt");
  System.out.println(added);
  added = ref.addIngredient("Oil");
  System.out.println(added);
  added = ref.addIngredient("Vegetables");
  System.out.println(added);
  added = ref.addIngredient("Water");
  System.out.println(added);
  added = ref.addIngredient("Spices");
  System.out.println(added);
  added = ref.addIngredient("Flavor");
  System.out.println(added);
  added = ref.addIngredient("Corn");
  System.out.println(added);
  added = ref.addIngredient("Carrot");
  System.out.println(added);
  added = ref.addIngredient("Peas");
  System.out.println(added);
  added = ref.addIngredient("Onion");
  System.out.println(added);
  ref.getIngredient();
  boolean updated = ref.updateIngredient("Noodles", "Wheat Noodles");
  System.out.println(updated + " Is Updated");
  ref.getIngredient();
  System.out.println(ref.deleteIngredient("Salt"));
  System.out.println(ref.deleteIngredient("InvalidIngredient"));
  ref.getIngredient();
 }
}