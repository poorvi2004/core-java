class House{
  String indoorgames[]= new String[6];
  int index;
  public boolean addGame(String value){
   boolean isAdded = false;
   if(index < indoorgames.length){
   if(value != null && !value.isEmpty()){
    indoorgames[index++] = value;
	isAdded = true;
	}else System.out.println(value +" invalid");
   }else System.out.println("House is fulled with indoorgames");
  return isAdded;
  }
public void getGame(){
	System.out.println("The available Games are");
for(String v: indoorgames){
   System.out.println(v);
}
}
public boolean updateGame(String existingGameName, String updatedGameName){
	boolean isUpdated = false;
for(int index=0; index<indoorgames.length; index++){
	if(indoorgames[index] != null && indoorgames[index].equals(existingGameName)){
		indoorgames[index] = updatedGameName;
		isUpdated = true;
		}
}
if(isUpdated == false){
	System.out.println(existingGameName + " is not found");
}
 return isUpdated;
}
public boolean deleteGame(String value){
	boolean isDeleted = false ;
for(int index=0; index<indoorgames.length ; index++){
	if(indoorgames[index] != null && indoorgames[index].equals(value)){
		for(int j=index; j<indoorgames.length-1 ; j++) indoorgames[j] = indoorgames[j+1];
		indoorgames[indoorgames.length-1] = null; this.index--;
		isDeleted = true ; break;
		}
}
if(isDeleted == false) System.out.println(value+ " is not found");
 return isDeleted;
}
}