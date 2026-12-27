package me.basmathy.uiautomation.utils;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public final class ElementWaits extends WebDriverWait {
    public ElementWaits(WebDriver driver, Duration timeout) {
        super(driver, timeout);
    }

    public WebElement visible(By locator) {
        return until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public void click(By locator) {
        until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    public void waitUntilHidden(By locator) {
        until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }
}
