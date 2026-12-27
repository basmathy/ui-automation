package me.basmathy.uiautomation.tests.mobile;

import io.appium.java_client.android.AndroidDriver;
import java.net.MalformedURLException;
import me.basmathy.uiautomation.configuration.TestConfiguration;
import me.basmathy.uiautomation.drivers.AndroidDriverFactory;
import me.basmathy.uiautomation.screens.WikipediaHomeScreen;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BaseMobileTest {
    private AndroidDriver driver;
    protected WikipediaHomeScreen homeScreen;

    @BeforeMethod(alwaysRun = true)
    public void startSession() throws MalformedURLException {
        var config = TestConfiguration.mobile();
        driver = AndroidDriverFactory.create(config);
        homeScreen = new WikipediaHomeScreen(driver, config.timeout());
    }

    @AfterMethod(alwaysRun = true)
    public void endSession() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
