package me.basmathy.uiautomation.providers;

import org.testng.annotations.DataProvider;

public final class DropdownDataProvider {
    @DataProvider(name = "options")
    public static Object[][] options() {
        return new Object[][] {{"Option 1"}, {"Option 2"}};
    }
}
