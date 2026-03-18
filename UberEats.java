class UberEats {
    static double price;

    public static double search(String itemName){

        //itemName = itemName.intern();

        if(itemName == "FalafelWrap"){ 
		price = 120; 
		return price;
		}
        if(itemName == "HummusPlate")
		{ price = 150; 
	     return price; 
	    }
         if(itemName == "Shawarma"){
			price = 180;
			return price; 
			}
         if(itemName == "GreekSalad")
		{ price = 130; 
	   return price; 
	   }
       if(itemName == "CaesarSalad"){ price = 140; return price; }
        if(itemName == "GrilledFish"){ price = 250; return price; }
        if(itemName == "BBQChickenWings"){ price = 220; return price; }
        if(itemName == "CheeseLasagna"){ price = 200; return price; }
        if(itemName == "ChickenLasagna"){ price = 240; return price; }
        if(itemName == "SpaghettiPasta"){ price = 180; return price; }
        if(itemName == "WhiteSaucePasta"){ price = 190; return price; }
        if(itemName == "RedSaucePasta"){ price = 170; return price; }
        if(itemName == "GarlicBread"){ price = 90; return price; }
        if(itemName == "StuffedGarlicBread"){ price = 120; return price; }
        if(itemName == "CheeseBalls"){ price = 110; return price; }
        if(itemName == "OnionRings"){ price = 100; return price; }
        if(itemName == "FrenchFries"){ price = 80; return price; }
        if(itemName == "PeriPeriFries"){ price = 100; return price; }
        if(itemName == "LoadedFries"){ price = 140; return price; }
        if(itemName == "HotDog"){ price = 130; return price; }
        if(itemName == "ChickenHotDog"){ price = 150; return price; }
        if(itemName == "Tacos"){ price = 160; return price; }
        if(itemName == "ChickenTacos"){ price = 180; return price; }
        if(itemName == "Nachos"){ price = 140; return price; }
        if(itemName == "CheeseNachos"){ price = 160; return price; }
        if(itemName == "BrownRiceBowl"){ price = 150; return price; }
        if(itemName == "QuinoaSalad"){ price = 170; return price; }
        if(itemName == "AvocadoToast"){ price = 130; return price; }
        if(itemName == "Pancakes"){ price = 120; return price; }
        if(itemName == "Waffles"){ price = 140; return price; }

        return price;
    }

    public static double search(String itemName, int quantity){

        itemName = itemName.intern();

        if(itemName == "FalafelWrap"){ return 120 * quantity; }
        if(itemName == "HummusPlate"){ return 150 * quantity; }
        if(itemName == "Shawarma"){ return 180 * quantity; }
        if(itemName == "GreekSalad"){ return 130 * quantity; }
        if(itemName == "CaesarSalad"){ return 140 * quantity; }
        if(itemName == "GrilledFish"){ return 250 * quantity; }
        if(itemName == "BBQChickenWings"){ return 220 * quantity; }
        if(itemName == "CheeseLasagna"){ return 200 * quantity; }
        if(itemName == "ChickenLasagna"){ return 240 * quantity; }
        if(itemName == "SpaghettiPasta"){ return 180 * quantity; }
        if(itemName == "WhiteSaucePasta"){ return 190 * quantity; }
        if(itemName == "RedSaucePasta"){ return 170 * quantity; }
        if(itemName == "GarlicBread"){ return 90 * quantity; }
        if(itemName == "StuffedGarlicBread"){ return 120 * quantity; }
        if(itemName == "CheeseBalls"){ return 110 * quantity; }
        if(itemName == "OnionRings"){ return 100 * quantity; }
        if(itemName == "FrenchFries"){ return 80 * quantity; }
        if(itemName == "PeriPeriFries"){ return 100 * quantity; }
        if(itemName == "LoadedFries"){ return 140 * quantity; }
        if(itemName == "HotDog"){ return 130 * quantity; }
        if(itemName == "ChickenHotDog"){ return 150 * quantity; }
        if(itemName == "Tacos"){ return 160 * quantity; }
        if(itemName == "ChickenTacos"){ return 180 * quantity; }
        if(itemName == "Nachos"){ return 140 * quantity; }
        if(itemName == "CheeseNachos"){ return 160 * quantity; }
        if(itemName == "BrownRiceBowl"){ return 150 * quantity; }
        if(itemName == "QuinoaSalad"){ return 170 * quantity; }
        if(itemName == "AvocadoToast"){ return 130 * quantity; }
        if(itemName == "Pancakes"){ return 120 * quantity; }
        if(itemName == "Waffles"){ return 140 * quantity; }

        return price;
    }
}