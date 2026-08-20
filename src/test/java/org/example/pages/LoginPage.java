package org.example.pages;

import org.example.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By username = By.name("username");
    private final By password = By.name("password");
    private final By submit   = By.cssSelector("input[value='Log In']");
    private final By error    = By.cssSelector("p.error");
    private final By title    = By.cssSelector("h1.title");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open() {
        driver.get(ConfigReader.get("base.url") + "/index.htm");
        return this;
    }

    public LoginPage login(String user, String pass) {
        type(username, user);
        type(password, pass);
        clickable(submit).click();
        return this;
    }

    public String errorMessage() {
        return visible(error).getText().trim();
    }

    public String pageTitle() {
        return visible(title).getText().trim();
    }
}