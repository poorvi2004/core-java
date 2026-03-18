class FoodPanda {
    static double price;

    public static double search(String itemName){

        //itemName = itemName.intern();

        if(itemName == "IdliSambar"){ price = 40; return price; }
        else if(itemName == "MeduVada"){ price = 35; return price; }
        else if(itemName == "SetDosa"){ price = 60; return price; }
        else if(itemName == "NeerDosa"){ price = 70; return price; }
        else if(itemName == "Pesarattu"){ price = 80; return price; }
        else if(itemName == "Appam"){ price = 75; return price; }
        else if(itemName == "Idiyappam"){ price = 90; return price; }
        else if(itemName == "KeralaParotta"){ price = 50; return price; }
        else if(itemName == "EggCurry"){ price = 120; return price; }
        else if(itemName == "MuttonCurry"){ price = 250; return price; }
        else if(itemName == "ChickenCurry"){ price = 180; return price; }
        else if(itemName == "FishFry"){ price = 200; return price; }
        else if(itemName == "PrawnCurry"){ price = 260; return price; }
        else if(itemName == "LemonRice"){ price = 80; return price; }
        else if(itemName == "TamarindRice"){ price = 90; return price; }
        else if(itemName == "CurdVada"){ price = 60; return price; }
        else if(itemName == "TomatoRice"){ price = 85; return price; }
        else if(itemName == "VegUpma"){ price = 50; return price; }
        else if(itemName == "RagiMudda"){ price = 70; return price; }
        else if(itemName == "SambarRice"){ price = 90; return price; }
        else if(itemName == "BisibeleBath"){ price = 110; return price; }
        else if(itemName == "AvarekaluRice"){ price = 120; return price; }
        else if(itemName == "PepperChicken"){ price = 200; return price; }
        else if(itemName == "MuttonBiryani"){ price = 280; return price; }
        else if(itemName == "EggBiryani"){ price = 150; return price; }
        else if(itemName == "GheeRice"){ price = 130; return price; }
        else if(itemName == "KesariBath"){ price = 60; return price; }
        else if(itemName == "MysorePak"){ price = 80; return price; }
        else if(itemName == "BadamHalwa"){ price = 120; return price; }
        else if(itemName == "FilterCoffee"){ price = 30; return price; }

        return price;
    }

    public static double search(String itemName, int quantity){

        itemName = itemName.intern();

        if(itemName == "IdliSambar"){ return 40 * quantity; }
        else if(itemName == "MeduVada"){ return 35 * quantity; }
        else if(itemName == "SetDosa"){ return 60 * quantity; }
        else if(itemName == "NeerDosa"){ return 70 * quantity; }
        else if(itemName == "Pesarattu"){ return 80 * quantity; }
        else if(itemName == "Appam"){ return 75 * quantity; }
        else if(itemName == "Idiyappam"){ return 90 * quantity; }
        else if(itemName == "KeralaParotta"){ return 50 * quantity; }
        else if(itemName == "EggCurry"){ return 120 * quantity; }
        else if(itemName == "MuttonCurry"){ return 250 * quantity; }
        else if(itemName == "ChickenCurry"){ return 180 * quantity; }
        else if(itemName == "FishFry"){ return 200 * quantity; }
        else if(itemName == "PrawnCurry"){ return 260 * quantity; }
        else if(itemName == "LemonRice"){ return 80 * quantity; }
        else if(itemName == "TamarindRice"){ return 90 * quantity; }
        else if(itemName == "CurdVada"){ return 60 * quantity; }
        else if(itemName == "TomatoRice"){ return 85 * quantity; }
        else if(itemName == "VegUpma"){ return 50 * quantity; }
        else if(itemName == "RagiMudda"){ return 70 * quantity; }
        else if(itemName == "SambarRice"){ return 90 * quantity; }
        else if(itemName == "BisibeleBath"){ return 110 * quantity; }
        else if(itemName == "AvarekaluRice"){ return 120 * quantity; }
        else if(itemName == "PepperChicken"){ return 200 * quantity; }
        else if(itemName == "MuttonBiryani"){ return 280 * quantity; }
        else if(itemName == "EggBiryani"){ return 150 * quantity; }
        else if(itemName == "GheeRice"){ return 130 * quantity; }
        else if(itemName == "KesariBath"){ return 60 * quantity; }
        else if(itemName == "MysorePak"){ return 80 * quantity; }
        else if(itemName == "BadamHalwa"){ return 120 * quantity; }
        else if(itemName == "FilterCoffee"){ return 30 * quantity; }

        return price;
    }
}