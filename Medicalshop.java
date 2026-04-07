class Medicalshop{
  String medicinenames[]= new String[10];
  int index;
  public boolean addMedicine(String value){
   boolean isAdded = false;
   if(index < medicinenames.length){
   if(value != null && !value.isEmpty()){
    medicinenames[index++] = value;
	isAdded = true;
	}else System.out.println(value +" invalid");
   }else System.out.println("Medicalshop is fulled with medicinenames");
  return isAdded;
  }
public void getMedicine(){
	System.out.println("The available Medicines are");
for(String v: medicinenames){
   System.out.println(v);
}
}
public boolean updateMedicine(String existingMedicineName, String updatedMedicineName){
	boolean isUpdated = false;
for(int index=0; index<medicinenames.length; index++){
	if(medicinenames[index] != null && medicinenames[index].equals(existingMedicineName)){
		medicinenames[index] = updatedMedicineName;
		isUpdated = true;
		}
}
if(isUpdated == false){
	System.out.println(existingMedicineName + " is not found");
}
 return isUpdated;
}
public boolean deleteMedicine(String value){
	boolean isDeleted = false ;
for(int index=0; index<medicinenames.length ; index++){
	if(medicinenames[index] != null && medicinenames[index].equals(value)){
		for(int j=index; j<medicinenames.length-1 ; j++) medicinenames[j] = medicinenames[j+1];
		medicinenames[medicinenames.length-1] = null; this.index--;
		isDeleted = true ; break;
		}
}
if(isDeleted == false) System.out.println(value+ " is not found");
 return isDeleted;
}
}