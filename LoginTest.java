package com.Ecommerce;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.Assert;

public class LoginTest {

    EcommerceApp app;

    @BeforeMethod
    public void setup() {
        app = new EcommerceApp();
    }

    @Test
    public void validLogin() {

        boolean result = app.login("admin@gmail.com", "12345");

        Assert.assertTrue(result);

        System.out.println("Valid Login Passed");
    }

    @Test
    public void invalidLogin() {

        boolean result = app.login("wrong@gmail.com", "wrong");

        Assert.assertFalse(result);

        System.out.println("Invalid Login Passed");
    }

    @Test
    public void emptyLoginFields() {

        boolean result = app.login("", "");

        Assert.assertFalse(result);

        System.out.println("Empty Login Validation Passed");
    }

    @Test
    public void verifyLoginStatus() {

        app.login("admin@gmail.com", "12345");

        Assert.assertTrue(app.isLoggedIn());

        System.out.println("Login Status Verified");
    }
}
