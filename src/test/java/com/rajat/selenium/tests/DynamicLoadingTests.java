package com.rajat.selenium.tests;

import com.rajat.selenium.base.BaseTest;
import com.rajat.selenium.pages.DynamicLoadingPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class DynamicLoadingTests extends BaseTest {

    @Test(groups = {"regression"}, description = "Explicit wait resolves an element rendered after a delay")
    public void waitsForDynamicallyLoadedElement() {
        DynamicLoadingPage page = new DynamicLoadingPage(driver).open();
        page.clickStart();
        assertEquals(page.waitForFinishText(), "Hello World!");
    }
}
