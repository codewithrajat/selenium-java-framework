package com.rajat.selenium.pages;

import com.rajat.selenium.config.ConfigManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By username = By.id("username");
    private final By password = By.id("password");
    private final By submit = By.cssSelector("button[type='submit']");
    private final By flash = By.id("flash");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open() {
        driver.get(ConfigManager.baseUrl() + "/login");
        return this;
    }

    public SecureAreaPage loginAs(String user, String pass) {
        type(username, user);
        type(password, pass);
        click(submit);
        return new SecureAreaPage(driver);
    }

    public String flashMessage() {
        return textOf(flash);
    }
}
