class HouseExecutor{
 public static void main(String[] a){
  House ref =new House();
  boolean added;
  added = ref.addGame("Carrom");
  System.out.println(added);
  added = ref.addGame("Chess");
  System.out.println(added);
  added = ref.addGame("Ludo");
  System.out.println(added);
  added = ref.addGame("Snakes");
  System.out.println(added);
  added = ref.addGame("Cards");
  System.out.println(added);
  added = ref.addGame("Puzzle");
  System.out.println(added);
  ref.getGame();
  boolean updated = ref.updateGame("Chess", "ChessBoard");
  System.out.println(updated + " Is Updated");
  ref.getGame();
  System.out.println(ref.deleteGame("Ludo"));
  System.out.println(ref.deleteGame("InvalidGame"));
  ref.getGame();
 }
}