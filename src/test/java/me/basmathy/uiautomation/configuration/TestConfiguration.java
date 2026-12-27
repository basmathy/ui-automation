package me.basmathy.uiautomation.configuration;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URI;
import java.time.Duration;
import java.util.Locale;
import java.util.Properties;

public final class TestConfiguration {
    private static final Properties DEFAULTS = load();

    private TestConfiguration() {}

    public record Web(URI baseUrl, String browser, boolean headless, Duration timeout) {}
    public record Mobile(URI appiumUrl, String udid, String appPackage, String appActivity, Duration timeout) {}
    public record Api(URI baseUrl, Duration timeout) {}

    public static Web web() {
        boolean headless = switch (required("headless").toLowerCase(Locale.ROOT)) {
            case "true" -> true;
            case "false" -> false;
            default -> throw new IllegalArgumentException("headless must be true or false");
        };
        return new Web(url("web.baseUrl"), required("browser").toLowerCase(Locale.ROOT), headless, timeout());
    }

    public static Mobile mobile() {
        return new Mobile(url("appium.url"), required("android.udid"),
                required("android.appPackage"), required("android.appActivity"), timeout());
    }

    public static Api api() {
        return new Api(url("api.baseUrl"), timeout());
    }

    private static Properties load() {
        Properties properties = new Properties();
        try (var stream = TestConfiguration.class.getResourceAsStream("/config.properties")) {
            if (stream == null) {
                throw new IllegalStateException("Missing config.properties");
            }
            properties.load(stream);
            return properties;
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private static String required(String key) {
        String value = System.getProperty(key, DEFAULTS.getProperty(key));
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Missing configuration property: " + key);
        }
        return value.trim();
    }

    private static URI url(String key) {
        URI uri = URI.create(required(key));
        if (uri.getHost() == null || !("http".equals(uri.getScheme()) || "https".equals(uri.getScheme()))) {
            throw new IllegalArgumentException("Expected HTTP(S) URL for " + key);
        }
        return uri;
    }

    private static Duration timeout() {
        try {
            int seconds = Integer.parseInt(required("timeoutSeconds"));
            if (seconds > 0 && seconds <= Integer.MAX_VALUE / 1000) {
                return Duration.ofSeconds(seconds);
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("timeoutSeconds must be an integer", e);
        }
        throw new IllegalArgumentException("timeoutSeconds must be in range 1..2147483");
    }
}
