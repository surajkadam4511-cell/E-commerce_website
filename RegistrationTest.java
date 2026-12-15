package com.Ecommerce;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.Assert;

public class RegistrationTest {

    EcommerceApp app;

    @BeforeMethod
    public void setup() {
        app = new EcommerceApp();
    }

    @Test
    public void validRegistration() {

        boolean result = app.register("user@gmail.com", "12345");

        Assert.assertTrue(result);

        System.out.println("Registration Successful");
    }

    @Test
    public void existingEmailRegistration() {

        boolean result = app.register("admin@gmail.com", "12345");

        Assert.assertFalse(result);

        System.out.println("Existing Email Validation Passed");
    }

    @Test
    public void invalidEmailRegistration() {

        boolean result = app.register("usergmail.com", "12345");

        Assert.assertFalse(result);

        System.out.println("Invalid Email Validation Passed");
    }

    @Test
    public void emptyRegistrationFields() {

        boolean result = app.register("", "");

        Assert.assertFalse(result);

        System.out.println("Empty Registration Validation Passed");
    }
}
