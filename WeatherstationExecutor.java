class WeatherstationExecutor{
 public static void main(String[] a){
  Weatherstation ref =new Weatherstation();
  boolean added;
  added = ref.addTemp("20C");
  System.out.println(added);
  added = ref.addTemp("21C");
  System.out.println(added);
  added = ref.addTemp("22C");
  System.out.println(added);
  added = ref.addTemp("23C");
  System.out.println(added);
  added = ref.addTemp("24C");
  System.out.println(added);
  added = ref.addTemp("25C");
  System.out.println(added);
  added = ref.addTemp("26C");
  System.out.println(added);
  added = ref.addTemp("27C");
  System.out.println(added);
  added = ref.addTemp("28C");
  System.out.println(added);
  added = ref.addTemp("29C");
  System.out.println(added);
  added = ref.addTemp("30C");
  System.out.println(added);
  added = ref.addTemp("31C");
  System.out.println(added);
  added = ref.addTemp("32C");
  System.out.println(added);
  added = ref.addTemp("33C");
  System.out.println(added);
  added = ref.addTemp("34C");
  System.out.println(added);
  added = ref.addTemp("35C");
  System.out.println(added);
  added = ref.addTemp("36C");
  System.out.println(added);
  ref.getTemp();
  boolean updated = ref.updateTemp("20C", "20Celsius");
  System.out.println(updated + " Is Updated");
  ref.getTemp();
  System.out.println(ref.deleteTemp("25C"));
  System.out.println(ref.deleteTemp("InvalidTemp"));
  ref.getTemp();
 }
}