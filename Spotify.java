class Spotify{
  String artistnames[]= new String[10];
  int index;
  public boolean addArtist(String value){
   boolean isAdded = false;
   if(index < artistnames.length){
   if(value != null && !value.isEmpty()){
    artistnames[index++] = value;
	isAdded = true;
	}else System.out.println(value +" invalid");
   }else System.out.println("Spotify is fulled with artistnames");
  return isAdded;
  }
public void getArtist(){
	System.out.println("The available Artists are");
for(String v: artistnames){
   System.out.println(v);
}
}
public boolean updateArtist(String existingArtistName, String updatedArtistName){
	boolean isUpdated = false;
for(int index=0; index<artistnames.length; index++){
	if(artistnames[index] != null && artistnames[index].equals(existingArtistName)){
		artistnames[index] = updatedArtistName;
		isUpdated = true;
		}
}
if(isUpdated == false){
	System.out.println(existingArtistName + " is not found");
}
 return isUpdated;
}
public boolean deleteArtist(String value){
	boolean isDeleted = false ;
for(int index=0; index<artistnames.length ; index++){
	if(artistnames[index] != null && artistnames[index].equals(value)){
		for(int j=index; j<artistnames.length-1 ; j++) artistnames[j] = artistnames[j+1];
		artistnames[artistnames.length-1] = null; this.index--;
		isDeleted = true ; break;
		}
}
if(isDeleted == false) System.out.println(value+ " is not found");
 return isDeleted;
}
}