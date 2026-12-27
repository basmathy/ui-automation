package me.basmathy.uiautomation.drivers;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import java.net.MalformedURLException;
import me.basmathy.uiautomation.configuration.TestConfiguration;

public final class AndroidDriverFactory {
    private AndroidDriverFactory() {}

    public static AndroidDriver create(TestConfiguration.Mobile config) throws MalformedURLException {
        var options = new UiAutomator2Options()
                .setUdid(config.udid())
                .setAppPackage(config.appPackage())
                .setAppActivity(config.appActivity())
                .setNoReset(false)
                .setFullReset(false)
                .setAutoGrantPermissions(true);
        return new AndroidDriver(config.appiumUrl().toURL(), options);
    }
}
