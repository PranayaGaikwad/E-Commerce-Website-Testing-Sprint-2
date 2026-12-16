package com.main;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.Assert;

public class LogoutTest {
	
    User user;

    @BeforeClass
    public void setup() {
        user = new User("admin", "12345", "admin@gmail.com");
        user.register();
        user.login("admin", "12345");
    }

    @Test
    public void testLogout() {

        String result = user.logout();

        System.out.println("Logout: " + result);

        Assert.assertEquals(result, "Logout Successful");

        Assert.assertFalse(user.isLoggedIn());

        System.out.println("Login Status: " + user.isLoggedIn());
    }
}


