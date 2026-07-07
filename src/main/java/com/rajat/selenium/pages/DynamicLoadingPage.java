package com.rajat.selenium.pages;

import com.rajat.selenium.config.ConfigManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Example 2: the target element is added to the DOM after a delay. */
public class DynamicLoadingPage extends BasePage {

    private final By start = By.cssSelector("#start button");
    private final By finishText = By.cssSelector("#finish h4");

    public DynamicLoadingPage(WebDriver driver) {
        super(driver);
    }

    public DynamicLoadingPage open() {
        driver.get(ConfigManager.baseUrl() + "/dynamic_loading/2");
        return this;
    }

    public void clickStart() {
        click(start);
    }

    /** Waits (via the explicit wait in BasePage) for the element to appear, then reads it. */
    public String waitForFinishText() {
        return textOf(finishText);
    }
}
