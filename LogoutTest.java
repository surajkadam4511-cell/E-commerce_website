package com.Ecommerce;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.Assert;

public class LogoutTest {

    EcommerceApp app;

    @BeforeMethod
    public void setup() {
        app = new EcommerceApp();
    }

    @Test
    public void validLogout() {

        app.login("admin@gmail.com", "12345");

        boolean result = app.logout();

        Assert.assertTrue(result);

        System.out.println("Logout Successful");
    }

    @Test
    public void verifyLogoutStatus() {

        app.login("admin@gmail.com", "12345");
        app.logout();

        Assert.assertFalse(app.isLoggedIn());

        System.out.println("Logout Status Verified");
    }

    @Test
    public void logoutWithoutLogin() {

        boolean result = app.logout();

        Assert.assertFalse(result);

        System.out.println("Logout Without Login Rejected");
    }
}
