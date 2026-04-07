class YouTube{
  String videotitlenames[]= new String[15];
  int index;
  public boolean addVideo(String value){
   boolean isAdded = false;
   if(index < videotitlenames.length){
   if(value != null && !value.isEmpty()){
    videotitlenames[index++] = value;
	isAdded = true;
	}else System.out.println(value +" invalid");
   }else System.out.println("YouTube is fulled with videotitlenames");
  return isAdded;
  }
public void getVideo(){
	System.out.println("The available Videos are");
for(String v: videotitlenames){
   System.out.println(v);
}
}
public boolean updateVideo(String existingVideoName, String updatedVideoName){
	boolean isUpdated = false;
for(int index=0; index<videotitlenames.length; index++){
	if(videotitlenames[index] != null && videotitlenames[index].equals(existingVideoName)){
		videotitlenames[index] = updatedVideoName;
		isUpdated = true;
		}
}
if(isUpdated == false){
	System.out.println(existingVideoName + " is not found");
}
 return isUpdated;
}
public boolean deleteVideo(String value){
	boolean isDeleted = false ;
for(int index=0; index<videotitlenames.length ; index++){
	if(videotitlenames[index] != null && videotitlenames[index].equals(value)){
		for(int j=index; j<videotitlenames.length-1 ; j++) videotitlenames[j] = videotitlenames[j+1];
		videotitlenames[videotitlenames.length-1] = null; this.index--;
		isDeleted = true ; break;
		}
}
if(isDeleted == false) System.out.println(value+ " is not found");
 return isDeleted;
}
}