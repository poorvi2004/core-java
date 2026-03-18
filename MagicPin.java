class MagicPin {
    static double price;

    public static double search(String itemName){

        itemName = itemName.intern();

        if(itemName == "CholeBhature"){ price = 120; return price; }
        if(itemName == "RajmaChawal"){ price = 130; return price; }
        if(itemName == "AlooParatha"){ price = 80; return price; }
        if(itemName == "PaneerParatha"){ price = 100; return price; }
        if(itemName == "PavBhaji"){ price = 110; return price; }
        if(itemName == "VadaPav"){ price = 40; return price; }
        if(itemName == "MisalPav"){ price = 90; return price; }
        if(itemName == "SabudanaKhichdi"){ price = 70; return price; }
        if(itemName == "Thepla"){ price = 60; return price; }
        if(itemName == "Dhokla"){ price = 50; return price; }
        if(itemName == "Khandvi"){ price = 60; return price; }
        if(itemName == "Undhiyu"){ price = 150; return price; }
        if(itemName == "DalBaati"){ price = 140; return price; }
        if(itemName == "GatteKiSabzi"){ price = 130; return price; }
        if(itemName == "LaalMaas"){ price = 250; return price; }
        if(itemName == "KerSangri"){ price = 160; return price; }
        if(itemName == "MakkiDiRoti"){ price = 70; return price; }
        if(itemName == "SarsonDaSaag"){ price = 120; return price; }
        if(itemName == "AmritsariKulcha"){ price = 110; return price; }
        if(itemName == "ChanaMasala"){ price = 120; return price; }
        if(itemName == "BhindiMasala"){ price = 100; return price; }
        if(itemName == "BainganBharta"){ price = 110; return price; }
        if(itemName == "KadhiPakora"){ price = 90; return price; }
        if(itemName == "LaukiKofta"){ price = 130; return price; }
        if(itemName == "MalaiKofta"){ price = 150; return price; }
        if(itemName == "Rasgulla"){ price = 60; return price; }
        if(itemName == "GulabJamun"){ price = 70; return price; }
        if(itemName == "Jalebi"){ price = 80; return price; }
        if(itemName == "Rabri"){ price = 120; return price; }
        if(itemName == "Kulfi"){ price = 90; return price; }

        return price;
    }

    public static double search(String itemName, int quantity){

        itemName = itemName.intern();

        if(itemName == "CholeBhature"){ return 120 * quantity; }
        if(itemName == "RajmaChawal"){ return 130 * quantity; }
        if(itemName == "AlooParatha"){ return 80 * quantity; }
        if(itemName == "PaneerParatha"){ return 100 * quantity; }
        if(itemName == "PavBhaji"){ return 110 * quantity; }
        if(itemName == "VadaPav"){ return 40 * quantity; }
        if(itemName == "MisalPav"){ return 90 * quantity; }
        if(itemName == "SabudanaKhichdi"){ return 70 * quantity; }
        if(itemName == "Thepla"){ return 60 * quantity; }
        if(itemName == "Dhokla"){ return 50 * quantity; }
        if(itemName == "Khandvi"){ return 60 * quantity; }
        if(itemName == "Undhiyu"){ return 150 * quantity; }
        if(itemName == "DalBaati"){ return 140 * quantity; }
        if(itemName == "GatteKiSabzi"){ return 130 * quantity; }
        if(itemName == "LaalMaas"){ return 250 * quantity; }
        if(itemName == "KerSangri"){ return 160 * quantity; }
        if(itemName == "MakkiDiRoti"){ return 70 * quantity; }
        if(itemName == "SarsonDaSaag"){ return 120 * quantity; }
        if(itemName == "AmritsariKulcha"){ return 110 * quantity; }
        if(itemName == "ChanaMasala"){ return 120 * quantity; }
        if(itemName == "BhindiMasala"){ return 100 * quantity; }
        if(itemName == "BainganBharta"){ return 110 * quantity; }
        if(itemName == "KadhiPakora"){ return 90 * quantity; }
        if(itemName == "LaukiKofta"){ return 130 * quantity; }
        if(itemName == "MalaiKofta"){ return 150 * quantity; }
        if(itemName == "Rasgulla"){ return 60 * quantity; }
        if(itemName == "GulabJamun"){ return 70 * quantity; }
        if(itemName == "Jalebi"){ return 80 * quantity; }
        if(itemName == "Rabri"){ return 120 * quantity; }
        if(itemName == "Kulfi"){ return 90 * quantity; }

        return price;
    }
}