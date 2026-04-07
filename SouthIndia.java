class SouthIndia{
  String airportnames[]= new String[9];
  int index;
  public boolean addAirport(String value){
   boolean isAdded = false;
   if(index < airportnames.length){
   if(value != null && !value.isEmpty()){
    airportnames[index++] = value;
	isAdded = true;
	}else System.out.println(value +" invalid");
   }else System.out.println("SouthIndia is fulled with airportnames");
  return isAdded;
  }
public void getAirport(){
	System.out.println("The available Airports are");
for(String v: airportnames){
   System.out.println(v);
}
}
public boolean updateAirport(String existingAirportName, String updatedAirportName){
	boolean isUpdated = false;
for(int index=0; index<airportnames.length; index++){
	if(airportnames[index] != null && airportnames[index].equals(existingAirportName)){
		airportnames[index] = updatedAirportName;
		isUpdated = true;
		}
}
if(isUpdated == false){
	System.out.println(existingAirportName + " is not found");
}
 return isUpdated;
}
public boolean deleteAirport(String value){
	boolean isDeleted = false ;
for(int index=0; index<airportnames.length ; index++){
	if(airportnames[index] != null && airportnames[index].equals(value)){
		for(int j=index; j<airportnames.length-1 ; j++) airportnames[j] = airportnames[j+1];
		airportnames[airportnames.length-1] = null; this.index--;
		isDeleted = true ; break;
		}
}
if(isDeleted == false) System.out.println(value+ " is not found");
 return isDeleted;
}
}