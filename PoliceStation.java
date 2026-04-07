class PoliceStation{
  String casenames[]= new String[16];
  int index;
  public boolean addCase(String value){
   boolean isAdded = false;
   if(index < casenames.length){
   if(value != null && !value.isEmpty()){
    casenames[index++] = value;
	isAdded = true;
	}else System.out.println(value +" invalid");
   }else System.out.println("PoliceStation is fulled with casenames");
  return isAdded;
  }
public void getCase(){
	System.out.println("The available Cases are");
for(String v: casenames){
   System.out.println(v);
}
}
public boolean updateCase(String existingCaseName, String updatedCaseName){
	boolean isUpdated = false;
for(int index=0; index<casenames.length; index++){
	if(casenames[index] != null && casenames[index].equals(existingCaseName)){
		casenames[index] = updatedCaseName;
		isUpdated = true;
		}
}
if(isUpdated == false){
	System.out.println(existingCaseName + " is not found");
}
 return isUpdated;
}
public boolean deleteCase(String value){
	boolean isDeleted = false ;
for(int index=0; index<casenames.length ; index++){
	if(casenames[index] != null && casenames[index].equals(value)){
		for(int j=index; j<casenames.length-1 ; j++) casenames[j] = casenames[j+1];
		casenames[casenames.length-1] = null; this.index--;
		isDeleted = true ; break;
		}
}
if(isDeleted == false) System.out.println(value+ " is not found");
 return isDeleted;
}
}