package me.basmathy.uiautomation.pages;

import me.basmathy.uiautomation.utils.ElementWaits;
import org.openqa.selenium.By;

public final class CheckboxesPage {
    private static final By FIRST = By.cssSelector("#checkboxes input:first-of-type");
    private static final By SECOND = By.cssSelector("#checkboxes input:nth-of-type(2)");
    private final ElementWaits waits;

    CheckboxesPage(ElementWaits waits) {
        this.waits = waits;
    }

    public boolean isFirstSelected() {
        return waits.visible(FIRST).isSelected();
    }

    public boolean isSecondSelected() {
        return waits.visible(SECOND).isSelected();
    }

    public void toggleFirst() {
        waits.click(FIRST);
    }
}
