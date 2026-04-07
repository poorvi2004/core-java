class Weatherstation{
  String tempreadings[]= new String[17];
  int index;
  public boolean addTemp(String value){
   boolean isAdded = false;
   if(index < tempreadings.length){
   if(value != null && !value.isEmpty()){
    tempreadings[index++] = value;
	isAdded = true;
	}else System.out.println(value +" invalid");
   }else System.out.println("Weatherstation is fulled with tempreadings");
  return isAdded;
  }
public void getTemp(){
	System.out.println("The available Temperatures are");
for(String v: tempreadings){
   System.out.println(v);
}
}
public boolean updateTemp(String existingTempName, String updatedTempName){
	boolean isUpdated = false;
for(int index=0; index<tempreadings.length; index++){
	if(tempreadings[index] != null && tempreadings[index].equals(existingTempName)){
		tempreadings[index] = updatedTempName;
		isUpdated = true;
		}
}
if(isUpdated == false){
	System.out.println(existingTempName + " is not found");
}
 return isUpdated;
}
public boolean deleteTemp(String value){
	boolean isDeleted = false ;
for(int index=0; index<tempreadings.length ; index++){
	if(tempreadings[index] != null && tempreadings[index].equals(value)){
		for(int j=index; j<tempreadings.length-1 ; j++) tempreadings[j] = tempreadings[j+1];
		tempreadings[tempreadings.length-1] = null; this.index--;
		isDeleted = true ; break;
		}
}
if(isDeleted == false) System.out.println(value+ " is not found");
 return isDeleted;
}
}