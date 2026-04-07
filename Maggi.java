class Maggi{
  String ingredients[]= new String[12];
  int index;
  public boolean addIngredient(String value){
   boolean isAdded = false;
   if(index < ingredients.length){
   if(value != null && !value.isEmpty()){
    ingredients[index++] = value;
	isAdded = true;
	}else System.out.println(value +" invalid");
   }else System.out.println("Maggi is fulled with ingredients");
  return isAdded;
  }
public void getIngredient(){
	System.out.println("The available Ingredients are");
for(String v: ingredients){
   System.out.println(v);
}
}
public boolean updateIngredient(String existingIngredientName, String updatedIngredientName){
	boolean isUpdated = false;
for(int index=0; index<ingredients.length; index++){
	if(ingredients[index] != null && ingredients[index].equals(existingIngredientName)){
		ingredients[index] = updatedIngredientName;
		isUpdated = true;
		}
}
if(isUpdated == false){
	System.out.println(existingIngredientName + " is not found");
}
 return isUpdated;
}
public boolean deleteIngredient(String value){
	boolean isDeleted = false ;
for(int index=0; index<ingredients.length ; index++){
	if(ingredients[index] != null && ingredients[index].equals(value)){
		for(int j=index; j<ingredients.length-1 ; j++) ingredients[j] = ingredients[j+1];
		ingredients[ingredients.length-1] = null; this.index--;
		isDeleted = true ; break;
		}
}
if(isDeleted == false) System.out.println(value+ " is not found");
 return isDeleted;
}
}