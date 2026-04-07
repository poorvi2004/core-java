class Universe{
  String galaxies[]= new String[11];
  int index;
  public boolean addGalaxy(String value){
   boolean isAdded = false;
   if(index < galaxies.length){
   if(value != null && !value.isEmpty()){
    galaxies[index++] = value;
	isAdded = true;
	}else System.out.println(value +" invalid");
   }else System.out.println("Universe is fulled with galaxies");
  return isAdded;
  }
public void getGalaxy(){
	System.out.println("The available Galaxies are");
for(String v: galaxies){
   System.out.println(v);
}
}
public boolean updateGalaxy(String existingGalaxyName, String updatedGalaxyName){
	boolean isUpdated = false;
for(int index=0; index<galaxies.length; index++){
	if(galaxies[index] != null && galaxies[index].equals(existingGalaxyName)){
		galaxies[index] = updatedGalaxyName;
		isUpdated = true;
		}
}
if(isUpdated == false){
	System.out.println(existingGalaxyName + " is not found");
}
 return isUpdated;
}
public boolean deleteGalaxy(String value){
	boolean isDeleted = false ;
for(int index=0; index<galaxies.length ; index++){
	if(galaxies[index] != null && galaxies[index].equals(value)){
		for(int j=index; j<galaxies.length-1 ; j++) galaxies[j] = galaxies[j+1];
		galaxies[galaxies.length-1] = null; this.index--;
		isDeleted = true ; break;
		}
}
if(isDeleted == false) System.out.println(value+ " is not found");
 return isDeleted;
}
}