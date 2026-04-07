class Movie{
  String casts[]= new String[9];
  int index;
  public boolean addCast(String value){
   boolean isAdded = false;
   if(index < casts.length){
   if(value != null && !value.isEmpty()){
    casts[index++] = value;
	isAdded = true;
	}else System.out.println(value +" invalid");
   }else System.out.println("Movie is fulled with casts");
  return isAdded;
  }
public void getCast(){
	System.out.println("The available Casts are");
for(String v: casts){
   System.out.println(v);
}
}
public boolean updateCast(String existingCastName, String updatedCastName){
	boolean isUpdated = false;
for(int index=0; index<casts.length; index++){
	if(casts[index] != null && casts[index].equals(existingCastName)){
		casts[index] = updatedCastName;
		isUpdated = true;
		}
}
if(isUpdated == false){
	System.out.println(existingCastName + " is not found");
}
 return isUpdated;
}
public boolean deleteCast(String value){
	boolean isDeleted = false ;
for(int index=0; index<casts.length ; index++){
	if(casts[index] != null && casts[index].equals(value)){
		for(int j=index; j<casts.length-1 ; j++) casts[j] = casts[j+1];
		casts[casts.length-1] = null; this.index--;
		isDeleted = true ; break;
		}
}
if(isDeleted == false) System.out.println(value+ " is not found");
 return isDeleted;
}
}