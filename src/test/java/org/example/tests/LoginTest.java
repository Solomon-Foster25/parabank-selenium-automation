package org.example.tests;

import org.example.base.BaseTest;
import org.example.pages.LoginPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class LoginTest extends BaseTest {

    @Test(description = "Valid credentials reach the accounts overview")
    public void validLoginSucceeds() {
        String heading = new LoginPage(getDriver())
                .open()
                .login("john", "demo")
                .pageTitle();

        assertEquals(heading, "Accounts Overview");
    }

    @Test(description = "Bad password is rejected")
    public void invalidLoginFails() {
        String message = new LoginPage(getDriver())
                .open()
                .login("john", "wrongpassword")
                .errorMessage();

        assertEquals(message, "The username and password could not be verified.");
    }
}