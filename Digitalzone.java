class Digitalzone{
  String laptopbrand[]= new String[8];
  int index;
  public boolean addLaptop(String value){
   boolean isAdded = false;
   if(index < laptopbrand.length){
   if(value != null && !value.isEmpty()){
    laptopbrand[index++] = value;
	isAdded = true;
	}else System.out.println(value +" invalid");
   }else System.out.println("Digitalzone is fulled with laptopbrand");
  return isAdded;
  }
public void getLaptop(){
	System.out.println("The available Laptops are");
for(String v: laptopbrand){
   System.out.println(v);
}
}
public boolean updateLaptop(String existingLaptopName, String updatedLaptopName){
	boolean isUpdated = false;
for(int index=0; index<laptopbrand.length; index++){
	if(laptopbrand[index] != null && laptopbrand[index].equals(existingLaptopName)){
		laptopbrand[index] = updatedLaptopName;
		isUpdated = true;
		}
}
if(isUpdated == false){
	System.out.println(existingLaptopName + " is not found");
}
 return isUpdated;
}
public boolean deleteLaptop(String value){
	boolean isDeleted = false ;
for(int index=0; index<laptopbrand.length ; index++){
	if(laptopbrand[index] != null && laptopbrand[index].equals(value)){
		for(int j=index; j<laptopbrand.length-1 ; j++) laptopbrand[j] = laptopbrand[j+1];
		laptopbrand[laptopbrand.length-1] = null; this.index--;
		isDeleted = true ; break;
		}
}
if(isDeleted == false) System.out.println(value+ " is not found");
 return isDeleted;
}
}