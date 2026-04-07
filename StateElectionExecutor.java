class StateElectionExecutor{
 public static void main(String[] a){
  StateElection ref =new StateElection();
  boolean added;
  added = ref.addParty("BJP");
  System.out.println(added);
  added = ref.addParty("INC");
  System.out.println(added);
  added = ref.addParty("AAP");
  System.out.println(added);
  added = ref.addParty("JDS");
  System.out.println(added);
  added = ref.addParty("TMC");
  System.out.println(added);
  added = ref.addParty("BSP");
  System.out.println(added);
  added = ref.addParty("CPI");
  System.out.println(added);
  ref.getParty();
  boolean updated = ref.updateParty("BJP", "BharatiyaJanataParty");
  System.out.println(updated + " Is Updated");
  ref.getParty();
  System.out.println(ref.deleteParty("AAP"));
  System.out.println(ref.deleteParty("InvalidParty"));
  ref.getParty();
 }
}