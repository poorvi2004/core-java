class DoorDash {

    public static double search(String foodName){
        double price = 0.0;

        if(foodName.equals("BBQChicken")){
            price = 220.00;
            return price;
        }
        if(foodName.equals("GrilledFish")){
            price = 250.00;
            return price;
        }
        if(foodName.equals("Steak")){
            price = 300.00;
            return price;
        }
        if(foodName.equals("CheesePizza")){
            price = 180.00;
            return price;
        }
        if(foodName.equals("PepperoniPizza")){
            price = 260.00;
            return price;
        }
        if(foodName.equals("GarlicBread")){
            price = 90.00;
            return price;
        }
        if(foodName.equals("StuffedCrustPizza")){
            price = 280.00;
            return price;
        }
        if(foodName.equals("MacAndCheese")){
            price = 150.00;
            return price;
        }
        if(foodName.equals("CaesarSalad")){
            price = 120.00;
            return price;
        }
        if(foodName.equals("GreekSalad")){
            price = 130.00;
            return price;
        }
        if(foodName.equals("ChickenWings")){
            price = 200.00;
            return price;
        }
        if(foodName.equals("BuffaloWings")){
            price = 220.00;
            return price;
        }
        if(foodName.equals("Meatballs")){
            price = 180.00;
            return price;
        }
        if(foodName.equals("Lasagna")){
            price = 240.00;
            return price;
        }
        if(foodName.equals("Spaghetti")){
            price = 190.00;
            return price;
        }
        if(foodName.equals("Ravioli")){
            price = 210.00;
            return price;
        }
        if(foodName.equals("Tiramisu")){
            price = 160.00;
            return price;
        }
        if(foodName.equals("Cheesecake")){
            price = 170.00;
            return price;
        }
        if(foodName.equals("MilkTea")){
            price = 90.00;
            return price;
        }
        if(foodName.equals("BubbleTea")){
            price = 110.00;
            return price;
        }
        if(foodName.equals("IcedLatte")){
            price = 120.00;
            return price;
        }
        if(foodName.equals("Mocha")){
            price = 130.00;
            return price;
        }
        if(foodName.equals("HotChocolate")){
            price = 100.00;
            return price;
        }
        if(foodName.equals("Smoothie")){
            price = 140.00;
            return price;
        }
        if(foodName.equals("AvocadoToast")){
            price = 160.00;
            return price;
        }
        if(foodName.equals("Pancakes")){
            price = 150.00;
            return price;
        }
        if(foodName.equals("Waffles")){
            price = 160.00;
            return price;
        }
        if(foodName.equals("FrenchToast")){
            price = 140.00;
            return price;
        }
        if(foodName.equals("Croissant")){
            price = 90.00;
            return price;
        }
        if(foodName.equals("Bagel")){
            price = 80.00;
            return price;
        }

        return price;
    }

    public static double search(String foodName, int quantity){
        double price = 0.0;

        if(foodName.equals("BBQChicken")){
            price = 220.00 * quantity;
            return price;
        }
        if(foodName.equals("GrilledFish")){
            price = 250.00 * quantity;
            return price;
        }
        if(foodName.equals("Steak")){
            price = 300.00 * quantity;
            return price;
        }
        if(foodName.equals("CheesePizza")){
            price = 180.00 * quantity;
            return price;
        }
        if(foodName.equals("PepperoniPizza")){
            price = 260.00 * quantity;
            return price;
        }
        if(foodName.equals("GarlicBread")){
            price = 90.00 * quantity;
            return price;
        }
        if(foodName.equals("StuffedCrustPizza")){
            price = 280.00 * quantity;
            return price;
        }
        if(foodName.equals("MacAndCheese")){
            price = 150.00 * quantity;
            return price;
        }
        if(foodName.equals("CaesarSalad")){
            price = 120.00 * quantity;
            return price;
        }
        if(foodName.equals("GreekSalad")){
            price = 130.00 * quantity;
            return price;
        }
		if(foodName.equals("ChickenWings")){
            price = 200.00* quantity;
            return price;
        }
        if(foodName.equals("BuffaloWings")){
            price = 220.00 * quantity;
            return price;
        }
        if(foodName.equals("Meatballs")){
            price = 180.00 * quantity;
            return price;
        }
        if(foodName.equals("Lasagna")){
            price = 240.00* quantity;
            return price;
        }
        if(foodName.equals("Spaghetti")){
            price = 190.00 * quantity;
            return price;
        }
        if(foodName.equals("Ravioli")){
            price = 210.00 * quantity;
            return price;
        }
        if(foodName.equals("Tiramisu")){
            price = 160.00 * quantity;
            return price;
        }
        if(foodName.equals("Cheesecake")){
            price = 170.00 * quantity;
            return price;
        }
        if(foodName.equals("MilkTea")){
            price = 90.00* quantity;
            return price;
        }
        if(foodName.equals("BubbleTea")){
            price = 110.00 * quantity;
            return price;
        }
        if(foodName.equals("IcedLatte")){
            price = 120.00* quantity;
            return price;
        }
        if(foodName.equals("Mocha")){
            price = 130.00 * quantity;
            return price;
        }
        if(foodName.equals("HotChocolate")){
            price = 100.00 * quantity;
            return price;
        }
        if(foodName.equals("Smoothie")){
            price = 140.00 * quantity;
            return price;
        }
        if(foodName.equals("AvocadoToast")){
            price = 160.00 * quantity;
            return price;
        }
        if(foodName.equals("Pancakes")){
            price = 150.00 * quantity;
            return price;
        }
        if(foodName.equals("Waffles")){
            price = 160.00 * quantity;
            return price;
        }
        if(foodName.equals("FrenchToast")){
            price = 140.00* quantity;
            return price;
        }
        if(foodName.equals("Croissant")){
            price = 90.00 * quantity;
            return price;
        }
        if(foodName.equals("Bagel")){
            price = 80.00 * quantity;
            return price;
        }

        return price;
    }
}