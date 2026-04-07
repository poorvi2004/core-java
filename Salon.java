class Salon{
  String services[]= new String[7];
  int index;
  public boolean addService(String value){
   boolean isAdded = false;
   if(index < services.length){
   if(value != null && !value.isEmpty()){
    services[index++] = value;
	isAdded = true;
	}else System.out.println(value +" invalid");
   }else System.out.println("Salon is fulled with services");
  return isAdded;
  }
public void getService(){
	System.out.println("The available Services are");
for(String v: services){
   System.out.println(v);
}
}
public boolean updateService(String existingServiceName, String updatedServiceName){
	boolean isUpdated = false;
for(int index=0; index<services.length; index++){
	if(services[index] != null && services[index].equals(existingServiceName)){
		services[index] = updatedServiceName;
		isUpdated = true;
		}
}
if(isUpdated == false){
	System.out.println(existingServiceName + " is not found");
}
 return isUpdated;
}
public boolean deleteService(String value){
	boolean isDeleted = false ;
for(int index=0; index<services.length ; index++){
	if(services[index] != null && services[index].equals(value)){
		for(int j=index; j<services.length-1 ; j++) services[j] = services[j+1];
		services[services.length-1] = null; this.index--;
		isDeleted = true ; break;
		}
}
if(isDeleted == false) System.out.println(value+ " is not found");
 return isDeleted;
}
}