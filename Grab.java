class Grab {
    static double price;

    public static double search(String itemName){

        //itemName = itemName.intern();

        if(itemName == "SushiRoll"){
			price = 220; 
			return price;
			}
        else if(itemName == "Tempura")
		{ price = 200; 
	return price;
	}
        else if(itemName == "Ramen"){
			price = 180;

			return price; }
        else if(itemName == "UdonNoodles"){ 
		price = 170; 
		return price;
		}
        else if(itemName == "MisoSoup"){
			price = 90;
			return price; 
			}
        else if(itemName == "KimchiRice"){
			price = 150;
			return price; 
			}
        else if(itemName == "Bibimbap"){ 
		price = 200; 
		return price;
		}
        else if(itemName == "KoreanFriedChicken"){ 
		price = 240; 
		return price; 
		}
        else if(itemName == "SpringRolls"){ 
		price = 120; 
		return price; 
		}
        else if(itemName == "DimSum"){ 
		price = 160; 
		return price; 
		}
        else if(itemName == "BaoBuns"){ 
		price = 140; 
		return price; 
		}
        else if(itemName == "PadThai"){
			price = 180; 
			return price;
			}
        else if(itemName == "ThaiGreenCurry"){ 
		price = 210; 
		return price;
		}
        else if(itemName == "ThaiRedCurry"){ 
		price = 220; 
		return price; 
		}
        else if(itemName == "FriedWontons"){ 
		price = 130; 
		return price; 
		}
        else if(itemName == "DragonChicken"){
			price = 230; 
			return price; 
			}
        else if(itemName == "ChowMein"){
			price = 150; 
			return price; 
			}
        else if(itemName == "SingaporeNoodles"){
			price = 170; 
			return price; 
			}
        else if(itemName == "TeriyakiChicken"){ 
		price = 240;
		return price; 
		}
        else if(itemName == "TeriyakiPaneer"){ 
		price = 220;
		return price; 
		}
        else if(itemName == "MatchaLatte"){ 
		price = 140; 
		return price; 
		}
        else if(itemName == "BubbleTea"){
			price = 160; 
			return price;
			}
        else if(itemName == "ThaiIcedTea"){ 
		price = 120; 
		return price; 
		}
        else if(itemName == "CoconutWaterDrink"){ 
		price = 90; 
		return price;
		}
        else if(itemName == "LycheeJuice"){ 
		price = 110; 
		return price; 
		}
        else if(itemName == "MangoStickyRice"){ 
		price = 150; 
		return price;
		}
        else if(itemName == "SesameBalls"){ 
		price = 120; 
		return price; 
		}
        else if(itemName == "FortuneCookie"){ 
		price = 50;
		return price; 
		}
        else if(itemName == "EggTart"){ 
		price = 100; 
		return price; 
		}
        else if(itemName == "CustardBun"){ 
		price = 110; 
		return price; 
		}

        return price;
    }

    public static double search(String itemName, int quantity){

        itemName = itemName.intern();

        if(itemName == "SushiRoll"){ return 220 * quantity; }
        if(itemName == "Tempura"){ return 200 * quantity; }
        if(itemName == "Ramen"){ return 180 * quantity; }
        if(itemName == "UdonNoodles"){ return 170 * quantity; }
        if(itemName == "MisoSoup"){ return 90 * quantity; }
        if(itemName == "KimchiRice"){ return 150 * quantity; }
        if(itemName == "Bibimbap"){ return 200 * quantity; }
        if(itemName == "KoreanFriedChicken"){ return 240 * quantity; }
        if(itemName == "SpringRolls"){ return 120 * quantity; }
        if(itemName == "DimSum"){ return 160 * quantity; }
        if(itemName == "BaoBuns"){ return 140 * quantity; }
        if(itemName == "PadThai"){ return 180 * quantity; }
        if(itemName == "ThaiGreenCurry"){ return 210 * quantity; }
        if(itemName == "ThaiRedCurry"){ return 220 * quantity; }
        if(itemName == "FriedWontons"){ return 130 * quantity; }
        if(itemName == "DragonChicken"){ return 230 * quantity; }
        if(itemName == "ChowMein"){ return 150 * quantity; }
        if(itemName == "SingaporeNoodles"){ return 170 * quantity; }
        if(itemName == "TeriyakiChicken"){ return 240 * quantity; }
        if(itemName == "TeriyakiPaneer"){ return 220 * quantity; }
        if(itemName == "MatchaLatte"){ return 140 * quantity; }
        if(itemName == "BubbleTea"){ return 160 * quantity; }
        if(itemName == "ThaiIcedTea"){ return 120 * quantity; }
        if(itemName == "CoconutWaterDrink"){ return 90 * quantity; }
        if(itemName == "LycheeJuice"){ return 110 * quantity; }
        if(itemName == "MangoStickyRice"){ return 150 * quantity; }
        if(itemName == "SesameBalls"){ return 120 * quantity; }
        if(itemName == "FortuneCookie"){ return 50 * quantity; }
        if(itemName == "EggTart"){ return 100 * quantity; }
        if(itemName == "CustardBun"){ return 110 * quantity; }

        return price;
    }
}