class AmazonExecutor{
 public static void main(String[] a){
  Amazon ref =new Amazon();
  boolean added;
  added = ref.addCategory("Electronics");
  System.out.println(added);

  added = ref.addCategory("Clothing");
  System.out.println(added);

  added = ref.addCategory("Books");
  System.out.println(added);

  added = ref.addCategory("Home");
  System.out.println(added);

  added = ref.addCategory("Beauty");
  System.out.println(added);

  added = ref.addCategory("Sports");
  System.out.println(added);

  added = ref.addCategory("Toys");
  System.out.println(added);

  added = ref.addCategory("Groceries");
  System.out.println(added);

  added = ref.addCategory("Mobiles");
  System.out.println(added);

  added = ref.addCategory("Laptops");
  System.out.println(added);

  added = ref.addCategory("Furniture");
  System.out.println(added);

  added = ref.addCategory("Shoes");
  System.out.println(added);

  added = ref.addCategory("Watches");
  System.out.println(added);

  added = ref.addCategory("Jewelry");
  System.out.println(added);

  added = ref.addCategory("Baby");
  System.out.println(added);

  added = ref.addCategory("Automotive");
  System.out.println(added);

  added = ref.addCategory("Garden");
  System.out.println(added);

  added = ref.addCategory("Music");
  System.out.println(added);

  added = ref.addCategory("Movies");
  System.out.println(added);

  added = ref.addCategory("Health");
  System.out.println(added);

  added = ref.addCategory("Pet");
  System.out.println(added);

  ref.getCategory();

  boolean updated = ref.updateCategory("Electronics", "Consumer Electronics");
  System.out.println(updated + " Is Updated");

  ref.getCategory();

  System.out.println(ref.deleteCategory("Books"));
  System.out.println(ref.deleteCategory("InvalidItem"));

  ref.getCategory();

 }
}