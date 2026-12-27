package me.basmathy.uiautomation.tests.web;

import me.basmathy.uiautomation.pages.DropdownPage;
import me.basmathy.uiautomation.providers.DropdownDataProvider;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FormControlsTest extends BaseWebTest {
    @Test(groups = "web", dataProvider = "options", dataProviderClass = DropdownDataProvider.class)
    public void shouldSelectDropdownOption(String expectedOption) {
        DropdownPage page = homePage.openDropdown();
        page.selectByVisibleText(expectedOption);
        Assert.assertEquals(page.getSelectedOption(), expectedOption);
    }

    @Test(groups = "web")
    public void shouldToggleCheckboxIndependently() {
        var page = homePage.openCheckboxes();
        boolean first = page.isFirstSelected();
        boolean second = page.isSecondSelected();

        page.toggleFirst();
        Assert.assertEquals(page.isFirstSelected(), !first, "First checkbox after toggle");
        Assert.assertEquals(page.isSecondSelected(), second, "Second checkbox after toggle");

        page.toggleFirst();
        Assert.assertEquals(page.isFirstSelected(), first, "First checkbox after restore");
        Assert.assertEquals(page.isSecondSelected(), second, "Second checkbox after restore");
    }
}
