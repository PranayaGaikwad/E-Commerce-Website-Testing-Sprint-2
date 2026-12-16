package com.main;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.Assert;

public class LoginTest {

    User user;

    @BeforeClass
    public void setup() {
        user = new User("admin", "12345", "admin@gmail.com");
        user.register();
    }

    @Test(priority = 1)
    public void testValidLogin() {

        String result = user.login("admin", "12345");

        System.out.println("Login: " + result);

        Assert.assertEquals(result, "Login Successful");
    }

    @Test(priority = 2)
    public void testInvalidLogin() {

        String result = user.login("admin", "wrong");

        System.out.println("Invalid Login: " + result);

        Assert.assertEquals(result, "Invalid Username or Password");
    }
}

