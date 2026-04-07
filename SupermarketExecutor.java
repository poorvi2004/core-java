class SupermarketExecutor{
 public static void main(String[] a){
  Supermarket ref =new Supermarket();
  boolean added;
  added = ref.addProduct("Rice");
  System.out.println(added);
  added = ref.addProduct("Wheat");
  System.out.println(added);
  added = ref.addProduct("Oil");
  System.out.println(added);
  added = ref.addProduct("Sugar");
  System.out.println(added);
  added = ref.addProduct("Salt");
  System.out.println(added);
  added = ref.addProduct("Milk");
  System.out.println(added);
  added = ref.addProduct("Soap");
  System.out.println(added);
  added = ref.addProduct("Shampoo");
  System.out.println(added);
  ref.getProduct();
  boolean updated = ref.updateProduct("Rice", "BasmatiRice");
  System.out.println(updated + " Is Updated");
  ref.getProduct();
  System.out.println(ref.deleteProduct("Sugar"));
  System.out.println(ref.deleteProduct("InvalidProduct"));
  ref.getProduct();
 }
}