
package com.ecommerce;

import java.util.ArrayList;

public class EcommerceApp implements Authentication {

    // Encapsulation: Private data members
    private String registeredEmail = "admin@gmail.com";
    private String registeredPassword = "12345";

    private boolean loggedIn = false;
    private boolean productSelected = false;

    private ArrayList<String> products = new ArrayList<>();

    public EcommerceApp() {

        products.add("Laptop");
        products.add("Mobile");
        products.add("Headphones");
        products.add("Keyboard");
    }

    // Abstraction: Implementation of login method
    @Override
    public boolean login(String email, String password) {

        if (email.equals(registeredEmail) &&
            password.equals(registeredPassword)) {

            loggedIn = true;
            return true;
        }

        return false;
    }

    // Registration method
    public boolean register(String email, String password) {

        if (email == null || password == null ||
            email.isEmpty() || password.isEmpty()) {
            return false;
        }

        if (!email.contains("@") ||
            registeredEmail.equals(email)) {
            return false;
        }

        registeredEmail = email;
        registeredPassword = password;

        return true;
    }

    // Display products
    public ArrayList<String> displayProducts() {
        return products;
    }

    // Search product
    public boolean searchProduct(String name) {
        return products.contains(name);
    }

    // Select product
    public boolean selectProduct(String name) {

        if (products.contains(name)) {
            productSelected = true;
            return true;
        }

        return false;
    }

    // Payment method
    public boolean payment() {

        if (loggedIn && productSelected) {
            return true;
        }

        return false;
    }

    // Abstraction: Implementation of logout method
    @Override
    public boolean logout() {

        if (loggedIn) {
            loggedIn = false;
            return true;
        }

        return false;
    }

    // Check login status
    public boolean isLoggedIn() {
        return loggedIn;
    }
}
