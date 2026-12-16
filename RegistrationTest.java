package com.main;

import org.testng.annotations.Test;
import org.testng.Assert;


public class RegistrationTest {


    @Test(priority = 1)
    public void testRegistration() {

        User user = new User("admin", "12345", "admin@gmail.com");

        String result = user.register();

        System.out.println("Registration: " + result);

        Assert.assertEquals(result, "Registration Successful");
    }

    @Test(priority = 2)
    public void testDuplicateRegistration() {

        User user = new User("admin", "12345", "admin@gmail.com");

        String result = user.register();

        System.out.println("Duplicate Registration: " + result);

        Assert.assertEquals(result, "Username already exists");
    }
}

	
	
	

