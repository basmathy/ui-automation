package me.basmathy.uiautomation.pages;

import me.basmathy.uiautomation.utils.ElementWaits;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public final class JavaScriptAlertsPage {
    private static final By PROMPT = By.cssSelector("button[onclick='jsPrompt()']");
    private static final By RESULT = By.id("result");
    private final ElementWaits waits;

    JavaScriptAlertsPage(ElementWaits waits) {
        this.waits = waits;
    }

    public void submitPrompt(String text) {
        waits.click(PROMPT);
        Alert alert = waits.until(ExpectedConditions.alertIsPresent());
        alert.sendKeys(text);
        alert.accept();
        waits.until(ExpectedConditions.not(ExpectedConditions.alertIsPresent()));
    }

    public String getResult() {
        return waits.visible(RESULT).getText();
    }
}
