class T20Executor{
 public static void main(String[] a){
  T20 ref =new T20();
  boolean added;
  added = ref.addPlayer("Virat");
  System.out.println(added);
  added = ref.addPlayer("Rohit");
  System.out.println(added);
  added = ref.addPlayer("Dhoni");
  System.out.println(added);
  added = ref.addPlayer("Gill");
  System.out.println(added);
  added = ref.addPlayer("Rahul");
  System.out.println(added);
  added = ref.addPlayer("Hardik");
  System.out.println(added);
  added = ref.addPlayer("Jadeja");
  System.out.println(added);
  added = ref.addPlayer("Bumrah");
  System.out.println(added);
  added = ref.addPlayer("Pant");
  System.out.println(added);
  added = ref.addPlayer("Surya");
  System.out.println(added);
  added = ref.addPlayer("Shami");
  System.out.println(added);
  ref.getPlayer();
  boolean updated = ref.updatePlayer("Virat", "Virat Kohli");
  System.out.println(updated + " Is Updated");
  ref.getPlayer();
  System.out.println(ref.deletePlayer("Gill"));
  System.out.println(ref.deletePlayer("InvalidPlayer"));
  ref.getPlayer();
 }
}