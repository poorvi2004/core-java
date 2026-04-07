class Hugama{
  String shownames[]= new String[14];
  int index;
  public boolean addShow(String value){
   boolean isAdded = false;
   if(index < shownames.length){
   if(value != null && !value.isEmpty()){
    shownames[index++] = value;
	isAdded = true;
	}else System.out.println(value +" invalid");
   }else System.out.println("Hugama is fulled with shownames");
  return isAdded;
  }
public void getShow(){
	System.out.println("The available Shows are");
for(String v: shownames){
   System.out.println(v);
}
}
public boolean updateShow(String existingShowName, String updatedShowName){
	boolean isUpdated = false;
for(int index=0; index<shownames.length; index++){
	if(shownames[index] != null && shownames[index].equals(existingShowName)){
		shownames[index] = updatedShowName;
		isUpdated = true;
		}
}
if(isUpdated == false){
	System.out.println(existingShowName + " is not found");
}
 return isUpdated;
}
public boolean deleteShow(String value){
	boolean isDeleted = false ;
for(int index=0; index<shownames.length ; index++){
	if(shownames[index] != null && shownames[index].equals(value)){
		for(int j=index; j<shownames.length-1 ; j++) shownames[j] = shownames[j+1];
		shownames[shownames.length-1] = null; this.index--;
		isDeleted = true ; break;
		}
}
if(isDeleted == false) System.out.println(value+ " is not found");
 return isDeleted;
}
}