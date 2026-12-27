package me.basmathy.uiautomation.screens;

import me.basmathy.uiautomation.utils.ElementWaits;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Quotes;

public final class ArticleScreen {
    private static final By CONTENTS = By.id("page_contents");
    private static final String HEADINGS = "//android.webkit.WebView//*[@heading='true']";
    private static final By TITLE = By.xpath("(" + HEADINGS + ")[1]");
    // Wikipedia adds section actions once it has processed the article structure.
    private static final By SECTION_ACTION = By.xpath(
            "//android.webkit.WebView//*[starts-with(@content-desc, 'Edit section')]");
    private final ElementWaits waits;

    ArticleScreen(ElementWaits waits) {
        this.waits = waits;
        waits.visible(TITLE);
    }

    public String getTitle() {
        return waits.visible(TITLE).getText();
    }

    public boolean isTableOfContentsAvailable() {
        return waits.until(ExpectedConditions.elementToBeClickable(CONTENTS)).isEnabled();
    }

    public TableOfContentsScreen openTableOfContents() {
        waits.visible(SECTION_ACTION);
        return TableOfContentsScreen.open(waits, this, CONTENTS);
    }

    public boolean isSectionHeadingVisible(String section) {
        By heading = By.xpath(HEADINGS + "[@text=" + Quotes.escape(section) + "]");
        return waits.visible(heading).isDisplayed();
    }
}
