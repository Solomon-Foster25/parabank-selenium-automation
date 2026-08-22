package org.example.tests;

import org.example.base.BaseTest;
import org.example.pages.LoginPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class LoginTest extends BaseTest {

    @Test(description = "Log in with valid credentials")
    public void validLoginSucceeds() {
        String heading = new LoginPage(getDriver())
                .open()
                .login("john", "demo")
                .pageTitle();

        assertEquals(heading, "Accounts Overview");
    }

    @Test(description = "Log in with invalid password")
    public void invalidPasswordFails() {
        String message = new LoginPage(getDriver())
                .open()
                .login("john", "wrongpassword")
                .errorMessage();

        assertEquals(message, "The username and password could not be verified.");
    }

    @Test(description = "Log in with invalid username")
    public void invalidUsernameFails() {
        String message = new LoginPage(getDriver())
                .open()
                .login("nosuchuser", "demo")
                .errorMessage();

        assertEquals(message, "The username and password could not be verified.");
    }

    @Test(description = "Log in with empty password")
    public void emptyPassword() {
        String message = new LoginPage(getDriver())
                .open()
                .login("john", "")
                .errorMessage();

        assertEquals(message, "Please enter a username and password.");
    }

    @Test(description = "Log in with empty username")
    public void emptyUsername() {
        String message = new LoginPage(getDriver())
                .open()
                .login("", "demo")
                .errorMessage();

        assertEquals(message, "Please enter a username and password.");
    }

    @Test(description = "Submit login with both fields blank")
    public void emptyLoginInfo() {
        String message = new LoginPage(getDriver())
                .open()
                .login("", "")
                .errorMessage();

        assertEquals(message, "Please enter a username and password.");
    }

    @Test(description = "SQL injection")
    public void sqlInjection() {
        String message = new LoginPage(getDriver())
                .open()
                .login("'", "demo")
                .errorMessage();

        assertEquals(message, "The username and password could not be verified.");
    }

    @Test(description = "Log in with uppercase in username")
    public void uppercaseUsername() {
        String message = new LoginPage(getDriver())
                .open()
                .login("John", "demo")
                .errorMessage();

        assertEquals(message, "The username and password could not be verified.");
    }
}