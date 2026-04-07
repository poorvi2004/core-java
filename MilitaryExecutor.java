class MilitaryExecutor{
 public static void main(String[] a){
  Military ref =new Military();
  boolean added;
  added = ref.addWeapon("Rifle");
  System.out.println(added);
  added = ref.addWeapon("Pistol");
  System.out.println(added);
  added = ref.addWeapon("Tank");
  System.out.println(added);
  added = ref.addWeapon("Missile");
  System.out.println(added);
  added = ref.addWeapon("Grenade");
  System.out.println(added);
  added = ref.addWeapon("Drone");
  System.out.println(added);
  added = ref.addWeapon("Submarine");
  System.out.println(added);
  added = ref.addWeapon("Jet");
  System.out.println(added);
  added = ref.addWeapon("Helicopter");
  System.out.println(added);
  added = ref.addWeapon("Rocket");
  System.out.println(added);
  added = ref.addWeapon("Gun");
  System.out.println(added);
  added = ref.addWeapon("Sniper");
  System.out.println(added);
  added = ref.addWeapon("Cannon");
  System.out.println(added);
  added = ref.addWeapon("Radar");
  System.out.println(added);
  added = ref.addWeapon("Mine");
  System.out.println(added);
  added = ref.addWeapon("Torpedo");
  System.out.println(added);
  added = ref.addWeapon("Laser");
  System.out.println(added);
  ref.getWeapon();
  boolean updated = ref.updateWeapon("Rifle", "AssaultRifle");
  System.out.println(updated + " Is Updated");
  ref.getWeapon();
  System.out.println(ref.deleteWeapon("Tank"));
  System.out.println(ref.deleteWeapon("InvalidWeapon"));
  ref.getWeapon();
 }
}