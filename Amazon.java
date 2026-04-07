class Amazon{
  String categorynames[]= new String[21];
  int index;
  //create operation
  public boolean addCategory(String value){
   boolean isAdded = false;
   if(index < categorynames.length){
   if(value != null && !value.isEmpty()){
    categorynames[index++] = value;
	isAdded = true;
	}else System.out.println(value +"invalid");
   }else System.out.println("Amazon is fulled with categorynames");

  return isAdded;
  } 

public void getCategory(){
	System.out.println("The available Categories are");
for(String v: categorynames){
   System.out.println(v);
}
}
public boolean updateCategory(String existingCategoryName, String updatedCategoryName){
	boolean isUpdated = false;
for(int index=0; index<categorynames.length; index++){
	if(categorynames[index] != null && categorynames[index].equals(existingCategoryName)){
		categorynames[index] = updatedCategoryName;
		isUpdated = true;
		}
}
if(isUpdated == false){
	System.out.println(existingCategoryName + " is not found");
}
 return isUpdated;
}
public boolean deleteCategory(String value){
	boolean isDeleted = false ;
for(int index=0; index<categorynames.length ; index++){
	if(categorynames[index] != null && categorynames[index].equals(value)){
		for(int j=index; j<categorynames.length-1 ; j++) categorynames[j] = categorynames[j+1];
		categorynames[categorynames.length-1] = null; this.index--;
		isDeleted = true ; break;
		}
}	
if(isDeleted == false) System.out.println(value+ " is not found");
	
 return isDeleted;
}
}