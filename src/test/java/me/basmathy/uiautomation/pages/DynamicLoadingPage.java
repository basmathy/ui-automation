package me.basmathy.uiautomation.pages;

import me.basmathy.uiautomation.utils.ElementWaits;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public final class DynamicLoadingPage {
    private static final By EXAMPLE_ONE = By.cssSelector("a[href='/dynamic_loading/1']");
    private static final By START = By.cssSelector("#start button");
    private static final By MESSAGE = By.cssSelector("#finish h4");
    private final ElementWaits waits;

    DynamicLoadingPage(ElementWaits waits) {
        this.waits = waits;
    }

    public DynamicLoadingPage openExampleOne() {
        waits.click(EXAMPLE_ONE);
        waits.visible(START);
        return this;
    }

    public boolean isMessageDisplayed() {
        return waits.until(ExpectedConditions.presenceOfElementLocated(MESSAGE)).isDisplayed();
    }

    public void start() {
        waits.click(START);
    }

    public String getVisibleMessage() {
        return waits.visible(MESSAGE).getText();
    }
}
