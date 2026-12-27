package me.basmathy.uiautomation.screens;

import io.appium.java_client.android.AndroidDriver;
import java.time.Duration;
import me.basmathy.uiautomation.utils.ElementWaits;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public final class WikipediaHomeScreen {
    private static final By SKIP = By.id("fragment_onboarding_skip_button");
    private static final By SEARCH = By.id("search_container");
    private final ElementWaits waits;

    public WikipediaHomeScreen(AndroidDriver driver, Duration timeout) {
        waits = new ElementWaits(driver, timeout);
        waits.until(ExpectedConditions.or(ExpectedConditions.visibilityOfElementLocated(SKIP),
                ExpectedConditions.visibilityOfElementLocated(SEARCH)));
        if (!driver.findElements(SKIP).isEmpty()) {
            waits.click(SKIP);
        }
        waits.visible(SEARCH);
    }

    public ArticleSearchScreen openSearch() {
        waits.click(SEARCH);
        return new ArticleSearchScreen(waits);
    }
}
