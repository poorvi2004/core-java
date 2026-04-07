class Olympic{
  String sportnames[]= new String[11];
  int index;
  public boolean addSport(String value){
   boolean isAdded = false;
   if(index < sportnames.length){
   if(value != null && !value.isEmpty()){
    sportnames[index++] = value;
	isAdded = true;
	}else System.out.println(value +" invalid");
   }else System.out.println("Olympic is fulled with sportnames");
  return isAdded;
  }
public void getSport(){
	System.out.println("The available Sports are");
for(String v: sportnames){
   System.out.println(v);
}
}
public boolean updateSport(String existingSportName, String updatedSportName){
	boolean isUpdated = false;
for(int index=0; index<sportnames.length; index++){
	if(sportnames[index] != null && sportnames[index].equals(existingSportName)){
		sportnames[index] = updatedSportName;
		isUpdated = true;
		}
}
if(isUpdated == false){
	System.out.println(existingSportName + " is not found");
}
 return isUpdated;
}
public boolean deleteSport(String value){
	boolean isDeleted = false ;
for(int index=0; index<sportnames.length ; index++){
	if(sportnames[index] != null && sportnames[index].equals(value)){
		for(int j=index; j<sportnames.length-1 ; j++) sportnames[j] = sportnames[j+1];
		sportnames[sportnames.length-1] = null; this.index--;
		isDeleted = true ; break;
		}
}
if(isDeleted == false) System.out.println(value+ " is not found");
 return isDeleted;
}
}