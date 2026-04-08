class ECommerceExecutor {

    public static void main(String[] args) {

        ECommerce ecommerce = new ECommerce();

        Product product = new Product();
        product.productId = 1;
        product.productName = "Watch";
        product.category = "Electronics";
        product.brand = "Noise";
        product.price = 1500;

        boolean added = ecommerce.createProduct(product);
        System.out.println(added);

        Product productOne = new Product();
        productOne.productId = 2;
        productOne.productName = "Bottle";
        productOne.category = "Electronics";
        productOne.brand = "Steel";
        productOne.price = 500;

        boolean added1 = ecommerce.createProduct(productOne);
        System.out.println(added1);

        Product productTwo = new Product();
        productTwo.productId = 3;
        productTwo.productName = "Shoes";
        productTwo.category = "Footwear";
        productTwo.brand = "BerkandStock";
        productTwo.price = 12000;

        boolean added2 = ecommerce.createProduct(productTwo);
        System.out.println(added2);

        Product productThree = new Product();
        productThree.productId = 4;
        productThree.productName = "Watch";
        productThree.category = "Accessories";
        productThree.brand = "Fastrack";
        productThree.price = 2000;

        boolean added3 = ecommerce.createProduct(productThree);
        System.out.println(added3);
		
		Product productThirteen = new Product();
        productThirteen.productId = 14;
        productThirteen.productName = "Sunglasses";
        productThirteen.category = "Accessories";
        productThirteen.brand = "RayBan";
        productThirteen.price = 5000;

        

        boolean added4 = ecommerce.createProduct(productFour);
        System.out.println(added4);
		productFourteen.productId = 15;
        productFourteen.productName = "Bottle";
        productFourteen.category = "Home";
        productFourteen.brand = "Milton";
        productFourteen.price = 400;

        Product productFive = new Product();
        productFive.productId = 6;
        productFive.productName = "T-Shirt";
        productFive.category = "Clothing";
        productFive.brand = "Puma";
        productFive.price = 800;

        boolean added5 = ecommerce.createProduct(productFive);
        System.out.println(added5);

        Product productSix = new Product();
        productSix.productId = 7;
        productSix.productName = "Jeans";
        productSix.category = "Clothing";
        productSix.brand = "Levis";
        productSix.price = 2500;

        boolean added6 = ecommerce.createProduct(productSix);
        System.out.println(added6);

        Product productSeven = new Product();
        productSeven.productId = 8;
        productSeven.productName = "Tablet";
        productSeven.category = "Electronics";
        productSeven.brand = "Lenovo";
        productSeven.price = 18000;

        boolean added7 = ecommerce.createProduct(productSeven);
        System.out.println(added7);

        Product productEight = new Product();
        productEight.productId = 9;
        productEight.productName = "Camera";
        productEight.category = "Electronics";
        productEight.brand = "Canon";
        productEight.price = 40000;

        boolean added8 = ecommerce.createProduct(productEight);
        System.out.println(added8);

        Product productNine = new Product();
        productNine.productId = 10;
        productNine.productName = "Backpack";
        productNine.category = "Accessories";
        productNine.brand = "Skybags";
        productNine.price = 1500;

        boolean added9 = ecommerce.createProduct(productNine);
        System.out.println(added9);

        Product productTen = new Product();
        productTen.productId = 11;
        productTen.productName = "Keyboard";
        productTen.category = "Electronics";
        productTen.brand = "Logitech";
        productTen.price = 900;

        boolean added10 = ecommerce.createProduct(productTen);
        System.out.println(added10);

        Product productEleven = new Product();
        productEleven.productId = 12;
        productEleven.productName = "Mouse";
        productEleven.category = "Electronics";
        productEleven.brand = "Dell";
        productEleven.price = 600;

        boolean added11 = ecommerce.createProduct(productEleven);
        System.out.println(added11);

        Product productTwelve = new Product();
        productTwelve.productId = 13;
        productTwelve.productName = "Speaker";
        productTwelve.category = "Electronics";
        productTwelve.brand = "JBL";
        productTwelve.price = 3500;

        boolean added12 = ecommerce.createProduct(productTwelve);
        System.out.println(added12);

        Product productFour = new Product();
        productFour.productId = 5;
        productFour.productName = "Headphones";
        productFour.category = "Electronics";
        productFour.brand = "Boat";
        productFour.price = 1200;

        boolean added13 = ecommerce.createProduct(productThirteen);
        System.out.println(added13);

        Product productFive = new Product();
        productFive.productId = 6;
        productFive.productName = "T-Shirt";
        productFive.category = "Clothing";
        productFive.brand = "Puma";
        productFive.price = 800;

        boolean added14 = ecommerce.createProduct(productFourteen);
        System.out.println(added14);

        ecommerce.getProducts();
    }
}