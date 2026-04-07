class Course{
  String technologynames[]= new String[15];
  int index;
  public boolean addTech(String value){
   boolean isAdded = false;
   if(index < technologynames.length){
   if(value != null && !value.isEmpty()){
    technologynames[index++] = value;
	isAdded = true;
	}else System.out.println(value +" invalid");
   }else System.out.println("Course is fulled with technologynames");
  return isAdded;
  }
public void getTech(){
	System.out.println("The available Technologies are");
for(String v: technologynames){
   System.out.println(v);
}
}
public boolean updateTech(String existingTechName, String updatedTechName){
	boolean isUpdated = false;
for(int index=0; index<technologynames.length; index++){
	if(technologynames[index] != null && technologynames[index].equals(existingTechName)){
		technologynames[index] = updatedTechName;
		isUpdated = true;
		}
}
if(isUpdated == false){
	System.out.println(existingTechName + " is not found");
}
 return isUpdated;
}
public boolean deleteTech(String value){
	boolean isDeleted = false ;
for(int index=0; index<technologynames.length ; index++){
	if(technologynames[index] != null && technologynames[index].equals(value)){
		for(int j=index; j<technologynames.length-1 ; j++) technologynames[j] = technologynames[j+1];
		technologynames[technologynames.length-1] = null; this.index--;
		isDeleted = true ; break;
		}
}
if(isDeleted == false) System.out.println(value+ " is not found");
 return isDeleted;
}
}