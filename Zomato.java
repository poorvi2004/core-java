class Zomato {
    static double price;

    public static double search(String foodName) {
     double price = 0.0 ;
        if(foodName == "PaniPuri"){
			price=30;
			return price;
			}
        if(foodName == "MasalaDosa"){
			price=70;
			return price;
			}
        if(foodName == "RavaDosa"){
			price=80;
			return price;
			}
        if(foodName == "OnionUttapam"){
			price=90;
			return price;
			}
        if(foodName == "VegBiryani"){
			price=150;
			return price;
			}
        if(foodName == "Chicken65"){
			price=180;
			return price;
			}
        if(foodName == "GobiManchurian"){
			price=120;
			return price;
			}
        if(foodName == "ChilliChicken"){
			price=190;
			return price;
			}
        if(foodName == "VegFriedRice"){
			price=130;
			return price;
			}
        if(foodName == "EggFriedRice"){
			price=140;
			return price; 
			}
        if(foodName == "ChickenFriedRice"){
			price=160;
			return price;
			}
        if(foodName == "HakkaNoodles"){
			price=110;
			return price;
			}
        if(foodName == "SchezwanNoodles"){
			price=130;
			return price;
			}
        if(foodName == "PaneerTikka"){
			price=200;
			return price;
			}
        if(foodName == "ButterNaan"){
			price=40;
			return price;
			}
        if(foodName == "GarlicNaan"){
			price=50;
			return price;
			}
        if(foodName == "PalakPaneer"){
			price=180;
			return price;
			}
        if(foodName == "DalTadka"){
			price=120;
			return price;
			}
        if(foodName == "JeeraRice"){
			price=100;
			return price;
			}
        if(foodName == "CurdRice"){
			price=80;
			return price; 
			}
        if(foodName == "Lassi"){
			price=60;
			return price; 
			}
        if(foodName == "MangoShake"){
			price=90;
			return price;
			}
        if(foodName == "StrawberryShake"){
			price=100;
			return price;
			}
        if(foodName == "VanillaIcecream"){
			price=50;
			return price; 
			}
        if(foodName == "ButterscotchIcecream"){
			price=60;
			return price; 
			}
        if(foodName == "BlackForestCake"){
			price=120;
			return price; 
			}
        if(foodName == "WhiteForestCake"){
			price=130; 
			return price;
			}
        if(foodName == "VegBurger"){
			price=90;
			return price;
			}
        if(foodName == "ChickenBurger"){ 
		   price=120; 
		   return price; }
        if(foodName == "CheesePizza"){
			price=220;
			return price; }
        if(foodName == "VegPizza"){
			price=200;
			return price; 
			}
        if(foodName == "ChickenPizza"){
			price=250;
			return price;
			}
        if(foodName == "TandooriChicken"){
			price=300; 
			return price;
			}
        if(foodName == "GrilledChicken"){
			price=280;
			return price;
			}
        if(foodName == "FishCurry"){
			price=220;
			return price;
			}
        if(foodName == "CrabMasala"){
			price=260;
			return price;
			}
        if(foodName == "PrawnsFry"){
			price=270;
			return price; 
			}
        if(foodName == "VegThali"){
			price=140;
			return price;
			}
        if(foodName == "NonVegThali"){
			price=220;
			return price;
			}
        if(foodName == "SamosaChaat"){
			price=50;
			return price;
			}
        if(foodName == "DahiPuri"){
			price=60;
			return price; 
			}
        if(foodName == "SevPuri"){
			price=55;
			return price;
			}
        if(foodName == "BhelPuri"){
			price=50;
			return price;
			}
        if(foodName == "Kachori"){
			price=40;
			return price;
			}
        if(foodName == "Poha"){
			price=35;
			return price;
			}
        if(foodName == "Upma"){
			price=40;
			return price;
			}
        if(foodName == "BreadOmelette"){
			price=60;
			return price; 
			}
        if(foodName == "BoiledCorn"){
			price=30;
			return price;
			}
        if(foodName == "SweetCornSoup"){
			price=90;
			return price;
			}
        if(foodName == "TomatoSoup"){
			price=80;
			return price;
			}

        return price;
    }

    public static double search(String foodName, int quantity) {

        if(foodName == "PaniPuri")
			return 30 * quantity;
			
        if(foodName == "MasalaDosa")
			return 70 * quantity;
			
        if(foodName == "RavaDosa")
			return 80 * quantity;
			
        if(foodName == "OnionUttapam")
			return 90 * quantity;
			
        if(foodName == "VegBiryani")
			return 150 * quantity;
			
        if(foodName == "Chicken65")
			return 180 * quantity;
			
        if(foodName == "GobiManchurian")
			return 120 * quantity;
			
        if(foodName == "ChilliChicken")
			return 190 * quantity;
			
        if(foodName == "VegFriedRice")
			return 130 * quantity;
			
        if(foodName == "EggFriedRice")
			return 140 * quantity;
			
        if(foodName == "ChickenFriedRice")
			return 160 * quantity;
			
        if(foodName == "HakkaNoodles")
			return 110 * quantity;
			
        if(foodName == "SchezwanNoodles")
			return 130 * quantity;
			
        if(foodName == "PaneerTikka")
			return 200 * quantity;
			
        if(foodName == "ButterNaan")
			return 40 * quantity;
			
        if(foodName == "GarlicNaan")
			return 50 * quantity;
			
        if(foodName == "PalakPaneer")
			return 180 * quantity;
			
        if(foodName == "DalTadka")
			return 120 * quantity;
			
        if(foodName == "JeeraRice")
			return 100 * quantity;
			
        if(foodName == "CurdRice")
			return 80 * quantity;

        return price;
    }
}