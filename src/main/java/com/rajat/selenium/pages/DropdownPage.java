package com.rajat.selenium.pages;

import com.rajat.selenium.config.ConfigManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownPage extends BasePage {

    private final By dropdown = By.id("dropdown");

    public DropdownPage(WebDriver driver) {
        super(driver);
    }

    public DropdownPage open() {
        driver.get(ConfigManager.baseUrl() + "/dropdown");
        return this;
    }

    public void selectByText(String visibleText) {
        new Select(visible(dropdown)).selectByVisibleText(visibleText);
    }

    public String selectedOption() {
        return new Select(visible(dropdown)).getFirstSelectedOption().getText();
    }
}
