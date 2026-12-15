
package com.Ecommerce;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.Assert;

public class PaymentTest {

    EcommerceApp app;

    @BeforeMethod
    public void setup() {
        app = new EcommerceApp();
    }

    @Test
    public void validPayment() {

        app.login("admin@gmail.com", "12345");
        app.selectProduct("Laptop");

        boolean result = app.payment();

        Assert.assertTrue(result);

        System.out.println("Payment Successful");
    }

    @Test
    public void paymentWithoutLogin() {

        app.selectProduct("Laptop");

        boolean result = app.payment();

        Assert.assertFalse(result);

        System.out.println("Payment Without Login Rejected");
    }

    @Test
    public void paymentWithoutProduct() {

        app.login("admin@gmail.com", "12345");

        boolean result = app.payment();

        Assert.assertFalse(result);

        System.out.println("Payment Without Product Rejected");
    }
}
