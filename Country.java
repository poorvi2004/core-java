class Country{
  String states[]= new String[29];
  int index;
  public boolean addState(String state){
   boolean isAdded = false;
   if(index < states.length){
   if(state != null && !state.isEmpty()){
    states[index++] = state;
	isAdded = true;
	}else System.out.println(state +" invalid");
   }else System.out.println("Country is fulled with states");
  return isAdded;
  }
public void getState(){
	System.out.println("The available States are");
for(String v: states){
   System.out.println(v);
}
}
public boolean updateState(String existingStateName, String updatedStateName){
	boolean isUpdated = false;
for(int index=0; index<states.length; index++){
	if(states[index] != null && states[index].equals(existingStateName)){
		states[index] = updatedStateName;
		isUpdated = true;
		}
}
if(isUpdated == false){
	System.out.println(existingStateName + " is not found");
}
 return isUpdated;
}
public boolean deleteState(String state){
	boolean isDeleted = false ;
for(int index=0; index<states.length ; index++){
	if(states[index] != null && states[index].equals(state)){
		for(int j=index; j<states.length-1 ; j++) states[j] = states[j+1];
		states[states.length-1] = null; this.index--;
		isDeleted = true ; break;
		}
}
if(isDeleted == false) System.out.println(state+ " is not found");
 return isDeleted;
}
}