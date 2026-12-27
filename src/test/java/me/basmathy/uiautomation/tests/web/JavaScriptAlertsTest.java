package me.basmathy.uiautomation.tests.web;

import org.testng.Assert;
import org.testng.annotations.Test;

public class JavaScriptAlertsTest extends BaseWebTest {
    @Test(groups = "web")
    public void shouldSubmitPromptText() {
        var page = homePage.openJavaScriptAlerts();
        String input = "basmathy-42";
        page.submitPrompt(input);
        Assert.assertEquals(page.getResult(), "You entered: " + input);
    }
}
