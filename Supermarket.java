class Supermarket{
  String productnames[]= new String[8];
  int index;
  public boolean addProduct(String value){
   boolean isAdded = false;
   if(index < productnames.length){
   if(value != null && !value.isEmpty()){
    productnames[index++] = value;
	isAdded = true;
	}else System.out.println(value +" invalid");
   }else System.out.println("Supermarket is fulled with productnames");
  return isAdded;
  }
public void getProduct(){
	System.out.println("The available Products are");
for(String v: productnames){
   System.out.println(v);
}
}
public boolean updateProduct(String existingProductName, String updatedProductName){
	boolean isUpdated = false;
for(int index=0; index<productnames.length; index++){
	if(productnames[index] != null && productnames[index].equals(existingProductName)){
		productnames[index] = updatedProductName;
		isUpdated = true;
		}
}
if(isUpdated == false){
	System.out.println(existingProductName + " is not found");
}
 return isUpdated;
}
public boolean deleteProduct(String value){
	boolean isDeleted = false ;
for(int index=0; index<productnames.length ; index++){
	if(productnames[index] != null && productnames[index].equals(value)){
		for(int j=index; j<productnames.length-1 ; j++) productnames[j] = productnames[j+1];
		productnames[productnames.length-1] = null; this.index--;
		isDeleted = true ; break;
		}
}
if(isDeleted == false) System.out.println(value+ " is not found");
 return isDeleted;
}
}