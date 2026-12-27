package me.basmathy.uiautomation.tests.web;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DynamicElementsTest extends BaseWebTest {
    @Test(groups = "web")
    public void shouldAddAndRemoveElements() {
        var page = homePage.openAddRemoveElements();
        Assert.assertEquals(page.waitForDeleteCount(0), 0);
        page.addElement();
        page.addElement();
        Assert.assertEquals(page.waitForDeleteCount(2), 2);
        page.deleteFirst();
        Assert.assertEquals(page.waitForDeleteCount(1), 1);
    }

    @Test(groups = "web")
    public void shouldDisplayLoadedMessage() {
        var page = homePage.openDynamicLoading().openExampleOne();
        Assert.assertFalse(page.isMessageDisplayed(), "Message visible before Start");
        page.start();
        Assert.assertEquals(page.getVisibleMessage(), "Hello World!");
    }
}
