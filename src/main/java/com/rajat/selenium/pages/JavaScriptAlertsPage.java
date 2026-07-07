package com.rajat.selenium.pages;

import com.rajat.selenium.config.ConfigManager;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class JavaScriptAlertsPage extends BasePage {

    private final By jsAlert = By.cssSelector("button[onclick='jsAlert()']");
    private final By jsConfirm = By.cssSelector("button[onclick='jsConfirm()']");
    private final By jsPrompt = By.cssSelector("button[onclick='jsPrompt()']");
    private final By result = By.id("result");

    public JavaScriptAlertsPage(WebDriver driver) {
        super(driver);
    }

    public JavaScriptAlertsPage open() {
        driver.get(ConfigManager.baseUrl() + "/javascript_alerts");
        return this;
    }

    public void triggerAlertAndAccept() {
        click(jsAlert);
        alert().accept();
    }

    public void triggerConfirmAndDismiss() {
        click(jsConfirm);
        alert().dismiss();
    }

    public void triggerPromptAndEnter(String text) {
        click(jsPrompt);
        Alert alert = alert();
        alert.sendKeys(text);
        alert.accept();
    }

    public String result() {
        return textOf(result);
    }

    private Alert alert() {
        return wait.until(ExpectedConditions.alertIsPresent());
    }
}
