package com.Ecommerce;

// Abstraction using interface
public interface Authentication {

    boolean login(String email, String password);

    boolean logout();
}
