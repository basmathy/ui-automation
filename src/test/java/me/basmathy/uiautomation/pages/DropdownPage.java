package me.basmathy.uiautomation.pages;

import me.basmathy.uiautomation.utils.ElementWaits;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;

public final class DropdownPage {
    private static final By DROPDOWN = By.id("dropdown");
    private final ElementWaits waits;

    DropdownPage(ElementWaits waits) {
        this.waits = waits;
    }

    public void selectByVisibleText(String option) {
        new Select(waits.visible(DROPDOWN)).selectByVisibleText(option);
    }

    public String getSelectedOption() {
        return new Select(waits.visible(DROPDOWN)).getFirstSelectedOption().getText();
    }
}
