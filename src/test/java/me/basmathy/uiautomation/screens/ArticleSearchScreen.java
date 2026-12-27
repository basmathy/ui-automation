package me.basmathy.uiautomation.screens;

import me.basmathy.uiautomation.utils.ElementWaits;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public final class ArticleSearchScreen {
    private static final By INPUT = By.id("search_src_text");
    private static final By RESULTS = By.id("search_results_list");
    private static final By TITLE = By.id("page_list_item_title");
    private final ElementWaits waits;

    ArticleSearchScreen(ElementWaits waits) {
        this.waits = waits;
    }

    public ArticleSearchScreen enterQuery(String query) {
        WebElement input = waits.visible(INPUT);
        input.clear();
        input.sendKeys(query);
        return this;
    }

    private WebElement resultWithTitle(String title) {
        return waits.until(ExpectedConditions.refreshed(driver ->
                driver.findElement(RESULTS).findElements(TITLE).stream()
                        .filter(item -> title.equals(item.getText()) && item.isDisplayed())
                        .findFirst().orElse(null)));
    }

    public boolean hasResultWithTitle(String title) {
        return resultWithTitle(title).isDisplayed();
    }

    public ArticleScreen openResultByTitle(String title) {
        resultWithTitle(title).click();
        return new ArticleScreen(waits);
    }
}
