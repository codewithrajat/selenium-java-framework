package com.rajat.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SecureAreaPage extends BasePage {

    private final By header = By.cssSelector("h2");
    private final By flash = By.id("flash");
    private final By logout = By.cssSelector("a[href='/logout']");

    public SecureAreaPage(WebDriver driver) {
        super(driver);
    }

    public String header() {
        return textOf(header);
    }

    public String flashMessage() {
        return textOf(flash);
    }

    public boolean isLoggedIn() {
        return urlContains("/secure");
    }

    public LoginPage logout() {
        click(logout);
        urlContains("/login");
        return new LoginPage(driver);
    }
}
