package me.basmathy.uiautomation.screens;

import io.appium.java_client.AppiumBy;
import me.basmathy.uiautomation.utils.ElementWaits;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Quotes;

public final class TableOfContentsScreen {
    private static final By LIST = By.id("toc_list");
    private static final By ROW = By.id("page_toc_item_text");
    private final ElementWaits waits;
    private final ArticleScreen article;

    private TableOfContentsScreen(ElementWaits waits, ArticleScreen article) {
        this.waits = waits;
        this.article = article;
    }

    static TableOfContentsScreen open(ElementWaits waits, ArticleScreen article, By button) {
        waits.click(button);
        // Wikipedia can dismiss an empty drawer when the first article render finishes.
        waits.until(ExpectedConditions.or(ExpectedConditions.visibilityOfElementLocated(ROW),
                ExpectedConditions.invisibilityOfElementLocated(LIST)));
        if (waits.until(driver -> driver.findElements(LIST)).isEmpty()) {
            waits.click(button);
        }
        waits.visible(ROW);
        return new TableOfContentsScreen(waits, article);
    }

    public ArticleScreen selectSection(String section) {
        String escaped = section.replace("\\", "\\\\").replace("\"", "\\\"");
        By scroll = AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().resourceIdMatches(\".*:id/toc_list\"))"
                + ".setMaxSearchSwipes(12).scrollIntoView(new UiSelector()"
                + ".resourceIdMatches(\".*:id/page_toc_item_text\").text(\"" + escaped + "\"))");
        waits.visible(scroll);
        // Scrolling can recycle ListView rows. Resolve the visible item again before tapping.
        By item = By.xpath("//*[ends-with(@resource-id, ':id/toc_list')]"
                + "//*[@text=" + Quotes.escape(section) + "]");
        waits.click(item);
        waits.waitUntilHidden(LIST);
        return article;
    }
}
