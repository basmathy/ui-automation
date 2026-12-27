package me.basmathy.uiautomation.pages;

import me.basmathy.uiautomation.utils.ElementWaits;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public final class AddRemoveElementsPage {
    private static final By ADD = By.cssSelector("button[onclick='addElement()']");
    private static final By DELETE = By.cssSelector("#elements button.added-manually");
    private final ElementWaits waits;

    AddRemoveElementsPage(ElementWaits waits) {
        this.waits = waits;
        waits.visible(ADD);
    }

    public void addElement() {
        waits.click(ADD);
    }

    public void deleteFirst() {
        waits.click(DELETE);
    }

    public int waitForDeleteCount(int expected) {
        return waits.until(ExpectedConditions.numberOfElementsToBe(DELETE, expected)).size();
    }
}
