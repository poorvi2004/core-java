class Petshop{
  String accessories[]= new String[16];
  int index;
  public boolean addAccessory(String value){
   boolean isAdded = false;
   if(index < accessories.length){
   if(value != null && !value.isEmpty()){
    accessories[index++] = value;
	isAdded = true;
	}else System.out.println(value +" invalid");
   }else System.out.println("Petshop is fulled with accessories");
  return isAdded;
  }
public void getAccessory(){
	System.out.println("The available Accessories are");
for(String v: accessories){
   System.out.println(v);
}
}
public boolean updateAccessory(String existingAccessoryName, String updatedAccessoryName){
	boolean isUpdated = false;
for(int index=0; index<accessories.length; index++){
	if(accessories[index] != null && accessories[index].equals(existingAccessoryName)){
		accessories[index] = updatedAccessoryName;
		isUpdated = true;
		}
}
if(isUpdated == false){
	System.out.println(existingAccessoryName + " is not found");
}
 return isUpdated;
}
public boolean deleteAccessory(String value){
	boolean isDeleted = false ;
for(int index=0; index<accessories.length ; index++){
	if(accessories[index] != null && accessories[index].equals(value)){
		for(int j=index; j<accessories.length-1 ; j++) accessories[j] = accessories[j+1];
		accessories[accessories.length-1] = null; this.index--;
		isDeleted = true ; break;
		}
}
if(isDeleted == false) System.out.println(value+ " is not found");
 return isDeleted;
}
}