class EatSure {
    static double price;

    public static double search(String itemName){

        if(itemName.equals("Burger"))
		{ return 120; }
        else if(itemName.equals("Pizza"))
		{ return 250; }
        else if(itemName.equals("FrenchFries"))
		{ return 90; }
        else if(itemName.equals("Pasta"))
		{ return 180; }
        else if(itemName.equals("Sandwich"))
		{ return 100; }
        else if(itemName.equals("Momos"))
		{ return 110; }
        else if(itemName.equals("Noodles"))
		{ return 130; }
        else if(itemName.equals("Manchurian"))
		{ return 140; }
        else if(itemName.equals("FriedRice"))
		{ return 150; }
        else if(itemName.equals("ChickenBiryani"))
		{ return 220; }
        else if(itemName.equals("VegBiryani"))
		{ return 180; }
        else if(itemName.equals("PaneerButterMasala"))
		{ return 200; }
        else if(itemName.equals("ButterNaan"))
		{ return 50; }
        else if(itemName.equals("MasalaDosa"))
		{ return 80; }
        else if(itemName.equals("Idli"))
		{ return 40; }
        else if(itemName.equals("Vada"))
		{ return 35; }
        else if(itemName.equals("IceCream"))
		{ return 60; }
        else if(itemName.equals("ChocolateCake"))
		{ return 150; }
        else if(itemName.equals("GulabJamun"))
		{ return 70; }
        else if(itemName.equals("Rasgulla"))
		{ return 75; }
        else if(itemName.equals("PaniPuri"))
		{ return 50; }
        else if(itemName.equals("BhelPuri"))
		{ return 60; }
        else if(itemName.equals("SevPuri"))
		{ return 55; }
        else if(itemName.equals("DahiPuri"))
		{ return 65; }
        else if(itemName.equals("AlooParatha"))
		{ return 90; }
        else if(itemName.equals("PaneerParatha"))
		{ return 120; }
        else if(itemName.equals("CholeBhature"))
		{ return 140; }
        else if(itemName.equals("RajmaChawal"))
		{ return 130; }
        else if(itemName.equals("DalTadka"))
		{ return 110; }
        else if(itemName.equals("JeeraRice"))
		{ return 100; }
        else if(itemName.equals("VegPulao"))
		{ return 140; }
        else if(itemName.equals("ChickenTikka"))
		{ return 200; }
        else if(itemName.equals("PaneerTikka"))
		{ return 180; }
        else if(itemName.equals("SpringRoll"))
		{ return 120; }
        else if(itemName.equals("ChilliPaneer"))
		{ return 170; }
        else if(itemName.equals("HakkaNoodles"))
		{ return 150; }
        else if(itemName.equals("SchezwanRice"))
		{ return 160; }
        else if(itemName.equals("VegBurger"))
		{ return 110; }
        else if(itemName.equals("ChickenBurger"))
		{ return 150; }
        else if(itemName.equals("ColdCoffee"))
		{ return 90; }
        else if(itemName.equals("MilkShake"))
		{ return 100; }
        else if(itemName.equals("Brownie"))
		{ return 120; }
        else if(itemName.equals("Donut"))
		{ return 80; }
        else if(itemName.equals("Cupcake"))
		{ return 70; }
        else if(itemName.equals("FruitSalad"))
		{ return 90; }
        else if(itemName.equals("VegWrap"))
		{ return 100; }
        else if(itemName.equals("ChickenWrap"))
		{ return 140; }
        else if(itemName.equals("Tacos"))
		{ return 160; }
        else if(itemName.equals("Nachos"))
		{ return 150; }
        else {
            System.out.println("Item not found!");
            return 0;
        }
    }

    public static double search(String itemName, int quantity){

        if(itemName.equals("Burger"))
		{ return 120 * quantity; }
        else if(itemName.equals("Pizza"))
		{ return 250 * quantity; }
        else if(itemName.equals("FrenchFries"))
		{ return 90 * quantity; }
        else if(itemName.equals("Pasta"))
		{ return 180 * quantity; }
        else if(itemName.equals("Sandwich"))
		{ return 100 * quantity; }
        else if(itemName.equals("Momos"))
		{ return 110 * quantity; }
        else if(itemName.equals("Noodles"))
		{ return 130 * quantity; }
        else if(itemName.equals("Manchurian"))
		{ return 140 * quantity; }
        else if(itemName.equals("FriedRice"))
		{ return 150 * quantity; }
        else if(itemName.equals("ChickenBiryani"))
		{ return 220 * quantity; }
        else if(itemName.equals("VegBiryani"))
		{ return 180 * quantity; }
        else if(itemName.equals("PaneerButterMasala"))
		{ return 200 * quantity; }
        else if(itemName.equals("ButterNaan"))
		{ return 50 * quantity; }
        else if(itemName.equals("MasalaDosa"))
		{ return 80 * quantity; }
        else if(itemName.equals("Idli"))
		{ return 40 * quantity; }
        else if(itemName.equals("Vada"))
		{ return 35 * quantity; }
        else if(itemName.equals("IceCream"))
		{ return 60 * quantity; }
        else if(itemName.equals("ChocolateCake"))
		{ return 150 * quantity; }
        else if(itemName.equals("GulabJamun"))
		{ return 70 * quantity; }
        else if(itemName.equals("Rasgulla"))
		{ return 75 * quantity; }
        else if(itemName.equals("PaniPuri"))
		{ return 50 * quantity; }
        else if(itemName.equals("BhelPuri"))
		{ return 60 * quantity; }
        else if(itemName.equals("SevPuri"))
		{ return 55 * quantity; }
        else if(itemName.equals("DahiPuri"))
		{ return 65 * quantity; }
        else if(itemName.equals("AlooParatha"))
		{ return 90 * quantity; }
        else if(itemName.equals("PaneerParatha"))
		{ return 120 * quantity; }
        else if(itemName.equals("CholeBhature"))
		{ return 140 * quantity; }
        else if(itemName.equals("RajmaChawal"))
		{ return 130 * quantity; }
        else if(itemName.equals("DalTadka"))
		{ return 110 * quantity; }
        else if(itemName.equals("JeeraRice"))
		{ return 100 * quantity; }
        else if(itemName.equals("VegPulao"))
		{ return 140 * quantity; }
        else if(itemName.equals("ChickenTikka"))
		{ return 200 * quantity; }
        else if(itemName.equals("PaneerTikka"))
		{ return 180 * quantity; }
        else if(itemName.equals("SpringRoll"))
		{ return 120 * quantity; }
        else if(itemName.equals("ChilliPaneer"))
		{ return 170 * quantity; }
        else if(itemName.equals("HakkaNoodles"))
		{ return 150 * quantity; }
        else if(itemName.equals("SchezwanRice"))
		{ return 160 * quantity; }
        else if(itemName.equals("VegBurger"))
		{ return 110 * quantity; }
        else if(itemName.equals("ChickenBurger"))
		{ return 150 * quantity; }
        else if(itemName.equals("ColdCoffee"))
		{ return 90 * quantity; }
        else if(itemName.equals("MilkShake"))
		{ return 100 * quantity; }
        else if(itemName.equals("Brownie"))
		{ return 120 * quantity; }
        else if(itemName.equals("Donut"))
		{ return 80 * quantity; }
        else if(itemName.equals("Cupcake"))
		{ return 70 * quantity; }
        else if(itemName.equals("FruitSalad"))
		{ return 90 * quantity; }
        else if(itemName.equals("VegWrap"))
		{ return 100 * quantity; }
        else if(itemName.equals("ChickenWrap"))
		{ return 140 * quantity; }
        else if(itemName.equals("Tacos"))
		{ return 160 * quantity; }
        else if(itemName.equals("Nachos"))
		{ return 150 * quantity; }
        else {
            System.out.println("Item not found!");
            return 0;
        }
    }
}