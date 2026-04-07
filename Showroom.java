class Showroom{
  String managernames[]= new String[8];
  int index;
  public boolean addManager(String value){
   boolean isAdded = false;
   if(index < managernames.length){
   if(value != null && !value.isEmpty()){
    managernames[index++] = value;
	isAdded = true;
	}else System.out.println(value +" invalid");
   }else System.out.println("Showroom is fulled with managernames");
  return isAdded;
  }
public void getManager(){
	System.out.println("The available Managers are");
for(String v: managernames){
   System.out.println(v);
}
}
public boolean updateManager(String existingManagerName, String updatedManagerName){
	boolean isUpdated = false;
for(int index=0; index<managernames.length; index++){
	if(managernames[index] != null && managernames[index].equals(existingManagerName)){
		managernames[index] = updatedManagerName;
		isUpdated = true;
		}
}
if(isUpdated == false){
	System.out.println(existingManagerName + " is not found");
}
 return isUpdated;
}
public boolean deleteManager(String value){
	boolean isDeleted = false ;
for(int index=0; index<managernames.length ; index++){
	if(managernames[index] != null && managernames[index].equals(value)){
		for(int j=index; j<managernames.length-1 ; j++) managernames[j] = managernames[j+1];
		managernames[managernames.length-1] = null; this.index--;
		isDeleted = true ; break;
		}
}
if(isDeleted == false) System.out.println(value+ " is not found");
 return isDeleted;
}
}