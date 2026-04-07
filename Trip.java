class Trip{
  String places[]= new String[13];
  int index;
  public boolean addPlace(String value){
   boolean isAdded = false;
   if(index < places.length){
   if(value != null && !value.isEmpty()){
    places[index++] = value;
	isAdded = true;
	}else System.out.println(value +" invalid");
   }else System.out.println("Trip is fulled with places");
  return isAdded;
  }
public void getPlace(){
	System.out.println("The available Places are");
for(String v: places){
   System.out.println(v);
}
}
public boolean updatePlace(String existingPlaceName, String updatedPlaceName){
	boolean isUpdated = false;
for(int index=0; index<places.length; index++){
	if(places[index] != null && places[index].equals(existingPlaceName)){
		places[index] = updatedPlaceName;
		isUpdated = true;
		}
}
if(isUpdated == false){
	System.out.println(existingPlaceName + " is not found");
}
 return isUpdated;
}
public boolean deletePlace(String value){
	boolean isDeleted = false ;
for(int index=0; index<places.length ; index++){
	if(places[index] != null && places[index].equals(value)){
		for(int j=index; j<places.length-1 ; j++) places[j] = places[j+1];
		places[places.length-1] = null; this.index--;
		isDeleted = true ; break;
		}
}
if(isDeleted == false) System.out.println(value+ " is not found");
 return isDeleted;
}
}