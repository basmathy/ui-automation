package me.basmathy.uiautomation.tests.web;

import me.basmathy.uiautomation.configuration.TestConfiguration;
import me.basmathy.uiautomation.drivers.WebDriverFactory;
import me.basmathy.uiautomation.pages.HomePage;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BaseWebTest {
    private WebDriver driver;
    protected HomePage homePage;

    @BeforeMethod(alwaysRun = true)
    public void openHomePage() {
        var config = TestConfiguration.web();
        driver = WebDriverFactory.create(config);
        driver.get(config.baseUrl().toString());
        homePage = new HomePage(driver, config.timeout());
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
