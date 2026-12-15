
package com.main;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.Assert;

public class EcommerceTest {

    User user;
    Products p;

    @BeforeClass
    public void setup() {

        user = new User("admin", "12345", "admin@gmail.com");

        p = new Products();

        System.out.println("========== E-COMMERCE TESTING STARTED ==========");
    }

    @Test(priority = 1)
    public void testRegistration() {

        String result = user.register();

        System.out.println("\n----- REGISTRATION TEST -----");
        System.out.println("Registration: " + result);

        Assert.assertEquals(result, "Registration Successful");
    }

    @Test(priority = 2)
    public void testDuplicateRegistration() {

        User duplicate = new User("admin", "12345", "admin@gmail.com");

        String result = duplicate.register();

        System.out.println("\n----- DUPLICATE REGISTRATION TEST -----");
        System.out.println("Duplicate Registration: " + result);

        Assert.assertEquals(result, "Username already exists");
    }

    @Test(priority = 3)
    public void testValidLogin() {

        String result = user.login("admin", "12345");

        System.out.println("\n----- VALID LOGIN TEST -----");
        System.out.println("Login: " + result);

        Assert.assertEquals(result, "Login Successful");
    }

    @Test(priority = 4)
    public void testInvalidLogin() {

        String result = user.login("admin", "wrong");

        System.out.println("\n----- INVALID LOGIN TEST -----");
        System.out.println("Login: " + result);

        Assert.assertEquals(result, "Invalid Username or Password");
    }

    @Test(priority = 5)
    public void testDisplayProducts() {

        System.out.println("\n----- DISPLAY PRODUCTS TEST -----");
        System.out.println("Available Products:");

        p.displayProducts();
    }

    @Test(priority = 6)
    public void testSearchProduct() {

        String result = p.searchProduct("Mobile");

        System.out.println("\n----- SEARCH PRODUCT TEST -----");
        System.out.println("Searching for: Mobile");
        System.out.println("Search Result: " + result);

        Assert.assertEquals(result, "Product Found");
    }

    @Test(priority = 7)
    public void testAddToCart() {

        String result = p.addToCart("Laptop");

        System.out.println("\n----- ADD TO CART TEST -----");
        System.out.println("Product: Laptop");
        System.out.println("Cart Result: " + result);
        System.out.println("Total Items in Cart: " + p.getCartSize());

        Assert.assertEquals(result, "Product Added to Cart");
        Assert.assertEquals(p.getCartSize(), 1);
    }

    @Test(priority = 8)
    public void testLogout() {

        String result = user.logout();

        System.out.println("\n----- LOGOUT TEST -----");
        System.out.println("Logout: " + result);

        Assert.assertEquals(result, "Logout Successful");
        Assert.assertFalse(user.isLoggedIn());

        System.out.println("Login Status: " + user.isLoggedIn());
        System.out.println("\n========== E-COMMERCE TESTING COMPLETED ==========");
    }
}
