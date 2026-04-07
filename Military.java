class Military{
  String weaponnames[]= new String[17];
  int index;
  public boolean addWeapon(String value){
   boolean isAdded = false;
   if(index < weaponnames.length){
   if(value != null && !value.isEmpty()){
    weaponnames[index++] = value;
	isAdded = true;
	}else System.out.println(value +" invalid");
   }else System.out.println("Military is fulled with weaponnames");
  return isAdded;
  }
public void getWeapon(){
	System.out.println("The available Weapons are");
for(String v: weaponnames){
   System.out.println(v);
}
}
public boolean updateWeapon(String existingWeaponName, String updatedWeaponName){
	boolean isUpdated = false;
for(int index=0; index<weaponnames.length; index++){
	if(weaponnames[index] != null && weaponnames[index].equals(existingWeaponName)){
		weaponnames[index] = updatedWeaponName;
		isUpdated = true;
		}
}
if(isUpdated == false){
	System.out.println(existingWeaponName + " is not found");
}
 return isUpdated;
}
public boolean deleteWeapon(String value){
	boolean isDeleted = false ;
for(int index=0; index<weaponnames.length ; index++){
	if(weaponnames[index] != null && weaponnames[index].equals(value)){
		for(int j=index; j<weaponnames.length-1 ; j++) weaponnames[j] = weaponnames[j+1];
		weaponnames[weaponnames.length-1] = null; this.index--;
		isDeleted = true ; break;
		}
}
if(isDeleted == false) System.out.println(value+ " is not found");
 return isDeleted;
}
}