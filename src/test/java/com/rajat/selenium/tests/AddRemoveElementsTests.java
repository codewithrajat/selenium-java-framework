package com.rajat.selenium.tests;

import com.rajat.selenium.base.BaseTest;
import com.rajat.selenium.pages.AddRemoveElementsPage;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class AddRemoveElementsTests extends BaseTest {

    @Test(groups = {"smoke", "regression"}, description = "Adding elements creates matching delete buttons")
    public void addsElements() {
        AddRemoveElementsPage page = new AddRemoveElementsPage(driver).open();
        page.addElements(3);
        assertEquals(page.deleteButtonCount(), 3);
    }

    @Test(groups = {"regression"}, description = "Deleting an element removes one delete button")
    public void removesElement() {
        AddRemoveElementsPage page = new AddRemoveElementsPage(driver).open();
        page.addElements(3);
        page.deleteFirst();
        assertEquals(page.deleteButtonCount(), 2);
    }
}
