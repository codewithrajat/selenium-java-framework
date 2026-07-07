package com.rajat.selenium.tests;

import com.rajat.selenium.base.BaseTest;
import com.rajat.selenium.pages.JavaScriptAlertsPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class JavaScriptAlertsTests extends BaseTest {

    @Test(groups = {"regression"}, description = "Accepting a JS alert is reflected in the result")
    public void acceptsAlert() {
        JavaScriptAlertsPage page = new JavaScriptAlertsPage(driver).open();
        page.triggerAlertAndAccept();
        assertEquals(page.result(), "You successfully clicked an alert");
    }

    @Test(groups = {"regression"}, description = "Dismissing a JS confirm is reflected in the result")
    public void dismissesConfirm() {
        JavaScriptAlertsPage page = new JavaScriptAlertsPage(driver).open();
        page.triggerConfirmAndDismiss();
        assertEquals(page.result(), "You clicked: Cancel");
    }

    @Test(groups = {"regression"}, description = "Entering text into a JS prompt is reflected in the result")
    public void entersPromptText() {
        JavaScriptAlertsPage page = new JavaScriptAlertsPage(driver).open();
        page.triggerPromptAndEnter("Rajat");
        assertEquals(page.result(), "You entered: Rajat");
    }
}
