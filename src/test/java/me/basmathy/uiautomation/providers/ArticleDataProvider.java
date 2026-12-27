package me.basmathy.uiautomation.providers;

import me.basmathy.uiautomation.models.ArticleSearchCase;
import org.testng.annotations.DataProvider;

public final class ArticleDataProvider {
    public static final ArticleSearchCase MARS = new ArticleSearchCase("Mars", "Mars");
    public static final ArticleSearchCase MOON = new ArticleSearchCase("Moon", "Moon");
    public static final String MARS_SECTION = "Habitability and habitation";

    @DataProvider(name = "articles")
    public static Object[][] articles() {
        return new Object[][] {{MARS}, {MOON}};
    }
}
