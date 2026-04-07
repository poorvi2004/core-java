class Library{
  String booknames[]= new String[13];
  int index;
  public boolean addBook(String value){
   boolean isAdded = false;
   if(index < booknames.length){
   if(value != null && !value.isEmpty()){
    booknames[index++] = value;
	isAdded = true;
	}else System.out.println(value +" invalid");
   }else System.out.println("Library is fulled with booknames");
  return isAdded;
  }
public void getBook(){
	System.out.println("The available Books are");
for(String v: booknames){
   System.out.println(v);
}
}
public boolean updateBook(String existingBookName, String updatedBookName){
	boolean isUpdated = false;
for(int index=0; index<booknames.length; index++){
	if(booknames[index] != null && booknames[index].equals(existingBookName)){
		booknames[index] = updatedBookName;
		isUpdated = true;
		}
}
if(isUpdated == false){
	System.out.println(existingBookName + " is not found");
}
 return isUpdated;
}
public boolean deleteBook(String value){
	boolean isDeleted = false ;
for(int index=0; index<booknames.length ; index++){
	if(booknames[index] != null && booknames[index].equals(value)){
		for(int j=index; j<booknames.length-1 ; j++) booknames[j] = booknames[j+1];
		booknames[booknames.length-1] = null; this.index--;
		isDeleted = true ; break;
		}
}
if(isDeleted == false) System.out.println(value+ " is not found");
 return isDeleted;
}
}