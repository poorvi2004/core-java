class Swiggy {
static double price;

public static double search(String foodName){

    if(foodName.equals("PaneerTikka")){
        price = 180.00;
        return price;
    }
    if(foodName.equals("ChickenTikka")){
        price = 220.00;
        return price;
    }
    if(foodName.equals("VegBurger")){
        price = 90.00;
        return price;
    }
    if(foodName.equals("ChickenBurger")){
        price = 130.00;
        return price;
    }
    if(foodName.equals("VegPizza")){
        price = 150.00;
        return price;
    }
    if(foodName.equals("ChickenPizza")){
        price = 250.00;
        return price;
    }
    if(foodName.equals("MasalaDosa")){
        price = 70.00;
        return price;
    }
    if(foodName.equals("OnionDosa")){
        price = 80.00;
        return price;
    }
    if(foodName.equals("RavaDosa")){
        price = 75.00;
        return price;
    }
    if(foodName.equals("Upma")){
        price = 40.00;
        return price;
    }
    if(foodName.equals("Pongal")){
        price = 50.00;
        return price;
    }
    if(foodName.equals("VegPulav")){
        price = 120.00;
        return price;
    }
    if(foodName.equals("JeeraRice")){
        price = 110.00;
        return price;
    }
    if(foodName.equals("DalFry")){
        price = 130.00;
        return price;
    }
    if(foodName.equals("DalTadka")){
        price = 140.00;
        return price;
    }
    if(foodName.equals("ButterNaan")){
        price = 40.00;
        return price;
    }
    if(foodName.equals("GarlicNaan")){
        price = 50.00;
        return price;
    }
    if(foodName.equals("VegManchurian")){
        price = 160.00;
        return price;
    }
    if(foodName.equals("GobiManchurian")){
        price = 150.00;
        return price;
    }
    if(foodName.equals("ChilliChicken")){
        price = 200.00;
        return price;
    }
    if(foodName.equals("Chicken65")){
        price = 210.00;
        return price;
    }
    if(foodName.equals("VegRoll")){
        price = 60.00;
        return price;
    }
    if(foodName.equals("PaneerRoll")){
        price = 90.00;
        return price;
    }
    if(foodName.equals("MangoJuice")){
        price = 70.00;
        return price;
    }
    if(foodName.equals("OrangeJuice")){
        price = 65.00;
        return price;
    }
    if(foodName.equals("AppleJuice")){
        price = 80.00;
        return price;
    }
    if(foodName.equals("BlackCoffee")){
        price = 30.00;
        return price;
    }
    if(foodName.equals("GreenTea")){
        price = 25.00;
        return price;
    }
    if(foodName.equals("Lassi")){
        price = 50.00;
        return price;
    }
    if(foodName.equals("StrawberryShake")){
        price = 120.00;
        return price;
    }

    return price;
}


public static double search(String foodName, int quantity){

    if(foodName.equals("PaneerTikka")){
        price = 180.00 * quantity;
        return price;
    }
    if(foodName.equals("ChickenTikka")){
        price = 220.00 * quantity;
        return price;
    }
    if(foodName.equals("VegBurger")){
        price = 90.00 * quantity;
        return price;
    }
    if(foodName.equals("ChickenBurger")){
        price = 130.00 * quantity;
        return price;
    }
    if(foodName.equals("VegPizza")){
        price = 150.00 * quantity;
        return price;
    }
    if(foodName.equals("ChickenPizza")){
        price = 250.00 * quantity;
        return price;
    }
    if(foodName.equals("MasalaDosa")){
        price = 70.00 * quantity;
        return price;
    }
    if(foodName.equals("OnionDosa")){
        price = 80.00 * quantity;
        return price;
    }
    if(foodName.equals("RavaDosa")){
        price = 75.00 * quantity;
        return price;
    }
    if(foodName.equals("Upma")){
        price = 40.00 * quantity;
        return price;
    }
    if(foodName.equals("Pongal")){
        price = 50.00 * quantity;
        return price;
    }
    if(foodName.equals("VegPulav")){
        price = 120.00 * quantity;
        return price;
    }
    if(foodName.equals("JeeraRice")){
        price = 110.00 * quantity;
        return price;
    }
    if(foodName.equals("DalFry")){
        price = 130.00 * quantity;
        return price;
    }
    if(foodName.equals("DalTadka")){
        price = 140.00 * quantity;
        return price;
    }

    return price;
}
}