package me.basmathy.uiautomation.pages;

import java.time.Duration;
import me.basmathy.uiautomation.utils.ElementWaits;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public final class HomePage {
    private static final By DROPDOWN = By.linkText("Dropdown");
    private static final By CHECKBOXES = By.linkText("Checkboxes");
    private static final By ADD_REMOVE = By.linkText("Add/Remove Elements");
    private static final By DYNAMIC_LOADING = By.linkText("Dynamic Loading");
    private static final By ALERTS = By.linkText("JavaScript Alerts");
    private final ElementWaits waits;

    public HomePage(WebDriver driver, Duration timeout) {
        waits = new ElementWaits(driver, timeout);
    }

    public DropdownPage openDropdown() {
        waits.click(DROPDOWN);
        return new DropdownPage(waits);
    }

    public CheckboxesPage openCheckboxes() {
        waits.click(CHECKBOXES);
        return new CheckboxesPage(waits);
    }

    public AddRemoveElementsPage openAddRemoveElements() {
        waits.click(ADD_REMOVE);
        return new AddRemoveElementsPage(waits);
    }

    public DynamicLoadingPage openDynamicLoading() {
        waits.click(DYNAMIC_LOADING);
        return new DynamicLoadingPage(waits);
    }

    public JavaScriptAlertsPage openJavaScriptAlerts() {
        waits.click(ALERTS);
        return new JavaScriptAlertsPage(waits);
    }
}
