class T20{
  String playernames[]= new String[11];
  int index;
  public boolean addPlayer(String value){
   boolean isAdded = false;
   if(index < playernames.length){
   if(value != null && !value.isEmpty()){
    playernames[index++] = value;
	isAdded = true;
	}else System.out.println(value +" invalid");
   }else System.out.println("T20 is fulled with playernames");
  return isAdded;
  }
public void getPlayer(){
	System.out.println("The available Players are");
for(String v: playernames){
   System.out.println(v);
}
}
public boolean updatePlayer(String existingPlayerName, String updatedPlayerName){
	boolean isUpdated = false;
for(int index=0; index<playernames.length; index++){
	if(playernames[index] != null && playernames[index].equals(existingPlayerName)){
		playernames[index] = updatedPlayerName;
		isUpdated = true;
		}
}
if(isUpdated == false){
	System.out.println(existingPlayerName + " is not found");
}
 return isUpdated;
}
public boolean deletePlayer(String value){
	boolean isDeleted = false ;
for(int index=0; index<playernames.length ; index++){
	if(playernames[index] != null && playernames[index].equals(value)){
		for(int j=index; j<playernames.length-1 ; j++) playernames[j] = playernames[j+1];
		playernames[playernames.length-1] = null; this.index--;
		isDeleted = true ; break;
		}
}
if(isDeleted == false) System.out.println(value+ " is not found");
 return isDeleted;
}
}