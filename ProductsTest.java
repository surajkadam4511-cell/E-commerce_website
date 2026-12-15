package com.Ecommerce;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.Assert;

public class ProductsTest {

    EcommerceApp app;

    @BeforeMethod
    public void setup() {
        app = new EcommerceApp();
    }

    @Test
    public void displayProducts() {

        Assert.assertTrue(app.displayProducts().size() > 0);

        System.out.println("Products Displayed Successfully");
    }

    @Test
    public void searchProduct() {

        boolean result = app.searchProduct("Laptop");

        Assert.assertTrue(result);

        System.out.println("Product Search Passed");
    }

    @Test
    public void selectProduct() {

        boolean result = app.selectProduct("Mobile");

        Assert.assertTrue(result);

        System.out.println("Product Selected Successfully");
    }

    @Test
    public void unavailableProduct() {

        boolean result = app.searchProduct("Camera");

        Assert.assertFalse(result);

        System.out.println("Unavailable Product Validation Passed");
    }
}
