package com.main;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.Assert;

public class ProductTest {
    Products p;

    @BeforeClass
    public void setup() {
        p = new Products();
    }

    @Test(priority = 1)
    public void testDisplayProducts() {

        System.out.println("Available Products:");

        p.displayProducts();
    }

    @Test(priority = 2)
    public void testSearchProduct() {

        String result = p.searchProduct("Mobile");

        System.out.println("Search Result: " + result);

        Assert.assertEquals(result, "Product Found");
    }

    @Test(priority = 3)
    public void testAddToCart() {

        String result = p.addToCart("Laptop");

        System.out.println("Cart Result: " + result);

        Assert.assertEquals(result, "Product Added to Cart");

        Assert.assertEquals(p.getCartSize(), 1);
    }
}



