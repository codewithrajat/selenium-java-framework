package com.rajat.selenium.pages;

import com.rajat.selenium.config.ConfigManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddRemoveElementsPage extends BasePage {

    private final By addButton = By.cssSelector("button[onclick='addElement()']");
    private final By deleteButtons = By.cssSelector(".added-manually");

    public AddRemoveElementsPage(WebDriver driver) {
        super(driver);
    }

    public AddRemoveElementsPage open() {
        driver.get(ConfigManager.baseUrl() + "/add_remove_elements/");
        return this;
    }

    public void addElements(int count) {
        for (int i = 0; i < count; i++) {
            click(addButton);
        }
    }

    public int deleteButtonCount() {
        return driver.findElements(deleteButtons).size();
    }

    public void deleteFirst() {
        driver.findElements(deleteButtons).get(0).click();
    }
}
