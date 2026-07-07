package com.rajat.selenium.tests;

import com.rajat.selenium.base.BaseTest;
import com.rajat.selenium.pages.LoginPage;
import com.rajat.selenium.pages.SecureAreaPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public class LoginTests extends BaseTest {

    private static final String VALID_USER = "tomsmith";
    private static final String VALID_PASS = "SuperSecretPassword!";

    @Test(groups = {"smoke", "regression"}, description = "Valid credentials reach the secure area")
    public void validLoginSucceeds() {
        SecureAreaPage secure = new LoginPage(driver).open().loginAs(VALID_USER, VALID_PASS);
        assertTrue(secure.isLoggedIn(), "Should be on the secure area");
        assertTrue(secure.flashMessage().contains("You logged into a secure area!"),
                "Success flash should be shown");
    }

    @Test(groups = {"regression"}, description = "Invalid credentials are rejected")
    public void invalidLoginFails() {
        LoginPage login = new LoginPage(driver).open();
        login.loginAs("tomsmith", "wrong-password");
        assertTrue(login.flashMessage().contains("Your password is invalid!"),
                "Error flash should be shown");
    }

    @Test(groups = {"regression"}, description = "Logout returns the user to the login page")
    public void logoutReturnsToLogin() {
        SecureAreaPage secure = new LoginPage(driver).open().loginAs(VALID_USER, VALID_PASS);
        LoginPage login = secure.logout();
        assertFalse(login.flashMessage().isBlank(), "Logout flash should be shown");
        assertTrue(driver.getCurrentUrl().contains("/login"), "Should be back on the login page");
    }
}
