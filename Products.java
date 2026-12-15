
package com.main;

import java.util.ArrayList;

public class Products {

    private ArrayList<String> products = new ArrayList<>();

    private ArrayList<String> cart = new ArrayList<>();

    public Products() {

        products.add("Laptop");

        products.add("Mobile");

        products.add("Headphones");

        products.add("Keyboard");

        products.add("Mouse");

    }

    public String displayProducts() {

        String result = "";

        for (String product : products) {

            result += product + "\n";

        }

        System.out.println(result);

        return result;

    }

    public String searchProduct(String name) {

        if (products.contains(name)) {

            return "Product Found";

        }

        return "Product Not Found";

    }

    public String addToCart(String name) {

        if (products.contains(name)) {

            cart.add(name);

            return "Product Added to Cart";

        }

        return "Product Not Available"; 

    }

    public int getCartSize() {

        return cart.size();

    }

}
