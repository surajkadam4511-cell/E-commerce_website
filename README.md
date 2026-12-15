# E-Commerce Application Testing

## Project Overview

This project is a simple Java-based e-commerce application with TestNG
test cases. It demonstrates basic e-commerce workflows, including user
registration, login, logout, product display, product search, product
selection, and payment validation.

## Features

-   **User Registration:** Registers a new email and password, while
    rejecting empty fields, invalid email formats, and an already
    registered email.
-   **User Login:** Validates user credentials and tracks login status.
-   **User Logout:** Logs out a signed-in user and rejects logout
    attempts when no user is logged in.
-   **Product Management:** Displays available products, searches for
    products, and allows users to select an available product.
-   **Payment Validation:** Allows payment only when the user is logged
    in and has selected a product.

## Technologies Used

-   Java
-   TestNG
-   Java `ArrayList`

## Project Structure

``` text
Ecommerce/
├── EcommerceApp.java
├── RegistrationTest.java
├── LoginTest.java
├── LogoutTest.java
├── ProductsTest.java
└── PaymentTest.java
```

All classes in the supplied source files use the package
`com.Ecommerce`.

## Available Products

-   Laptop
-   Mobile
-   Headphones
-   Keyboard

## Test Coverage

  -----------------------------------------------------------------------
  Test Class                          Scenarios
  ----------------------------------- -----------------------------------
  `RegistrationTest`                  Valid registration, existing email,
                                      invalid email, and empty
                                      registration fields

  `LoginTest`                         Valid login, invalid login, empty
                                      login fields, and login status
                                      verification

  `LogoutTest`                        Successful logout, logout status
                                      verification, and logout without
                                      login

  `ProductsTest`                      Display products, search for a
                                      product, select a product, and
                                      search for an unavailable product

  `PaymentTest`                       Successful payment, payment without
                                      login, and payment without product
                                      selection
  -----------------------------------------------------------------------

## How to Run

1.  Open the project in Eclipse or another Java IDE.
2.  Make sure Java and the TestNG library are configured.
3.  Keep the source files in the `com.Ecommerce` package.
4.  Right-click an individual test class and select **Run As → TestNG
    Test**.
5.  Review the TestNG results.

## Sample Login Credentials

-   **Email:** `admin@gmail.com`
-   **Password:** `12345`

## Notes

-   This is a basic learning/demo application.
-   The application uses in-memory data and does not connect to a
    database.
-   The payment method checks login and product-selection status; it
    does not process a real payment.

## Author

Suraj Kadam
