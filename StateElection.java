class StateElection{
  String partynames[]= new String[7];
  int index;
  public boolean addParty(String value){
   boolean isAdded = false;
   if(index < partynames.length){
   if(value != null && !value.isEmpty()){
    partynames[index++] = value;
	isAdded = true;
	}else System.out.println(value +" invalid");
   }else System.out.println("StateElection is fulled with partynames");
  return isAdded;
  }
public void getParty(){
	System.out.println("The available Parties are");
for(String v: partynames){
   System.out.println(v);
}
}
public boolean updateParty(String existingPartyName, String updatedPartyName){
	boolean isUpdated = false;
for(int index=0; index<partynames.length; index++){
	if(partynames[index] != null && partynames[index].equals(existingPartyName)){
		partynames[index] = updatedPartyName;
		isUpdated = true;
		}
}
if(isUpdated == false){
	System.out.println(existingPartyName + " is not found");
}
 return isUpdated;
}
public boolean deleteParty(String value){
	boolean isDeleted = false ;
for(int index=0; index<partynames.length ; index++){
	if(partynames[index] != null && partynames[index].equals(value)){
		for(int j=index; j<partynames.length-1 ; j++) partynames[j] = partynames[j+1];
		partynames[partynames.length-1] = null; this.index--;
		isDeleted = true ; break;
		}
}
if(isDeleted == false) System.out.println(value+ " is not found");
 return isDeleted;
}
}