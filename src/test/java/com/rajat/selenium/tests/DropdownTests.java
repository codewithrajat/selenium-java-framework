package com.rajat.selenium.tests;

import com.rajat.selenium.base.BaseTest;
import com.rajat.selenium.pages.DropdownPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class DropdownTests extends BaseTest {

    @Test(groups = {"regression"}, description = "Selecting a dropdown option updates the selection")
    public void selectsOption() {
        DropdownPage page = new DropdownPage(driver).open();

        page.selectByText("Option 1");
        assertEquals(page.selectedOption(), "Option 1");

        page.selectByText("Option 2");
        assertEquals(page.selectedOption(), "Option 2");
    }
}
