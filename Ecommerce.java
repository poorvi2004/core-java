class ECommerce {
    Product products[] = new Product[15];
    int index;

    public boolean createProduct(Product product) {
        boolean isProductAdded = false;

        boolean isIdValid = false;
        boolean isNameValid = false;
        boolean isCategoryValid = false;
        boolean isPriceValid = false;
        boolean isBrandValid = false;

        if (product.productId > 0) {
            isIdValid = true;
        } else {
            System.out.println(product.productId + " not valid");
        }

        if (product.price > 0) {
            isPriceValid = true;
        } else {
            System.out.println(product.price + " not valid");
        }

        if (product.productName != null && !product.productName.isEmpty()) {
            isNameValid = true;
        } else {
            System.out.println(product.productName + " not valid");
        }

        if (product.category != null && !product.category.isEmpty()) {
            isCategoryValid = true;
        } else {
            System.out.println(product.category + " not valid");
        }

        if (product.brand != null && !product.brand.isEmpty()) {
            isBrandValid = true;
        } else {
            System.out.println(product.brand + " not valid");
        }

        if (isIdValid && isNameValid && isCategoryValid && isPriceValid && isBrandValid) {
            products[index++] = product;
            isProductAdded = true;
        }

        return isProductAdded;
    }

    public void getProducts() {
        System.out.println("Invoked getProducts");

        for (Product product : products) {
            if (product != null) {
                System.out.println("Product Id: " + product.productId);
                System.out.println("Product Name: " + product.productName);
                System.out.println("Category: " + product.category);
                System.out.println("Brand: " + product.brand);
                System.out.println("Price: " + product.price);
            
            }
        }
    }
}