package me.basmathy.uiautomation.tests.mobile;

import static me.basmathy.uiautomation.providers.ArticleDataProvider.MARS;
import static me.basmathy.uiautomation.providers.ArticleDataProvider.MARS_SECTION;
import static me.basmathy.uiautomation.providers.ArticleDataProvider.MOON;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ArticleNavigationTest extends BaseMobileTest {
    @Test(groups = "mobile")
    public void shouldOpenSelectedArticle() {
        var article = homeScreen.openSearch().enterQuery(MOON.query())
                .openResultByTitle(MOON.expectedTitle());
        Assert.assertEquals(article.getTitle(), MOON.expectedTitle());
        Assert.assertTrue(article.isTableOfContentsAvailable(), "Contents is unavailable");
    }

    @Test(groups = "mobile")
    public void shouldNavigateToArticleSection() {
        var article = homeScreen.openSearch().enterQuery(MARS.query())
                .openResultByTitle(MARS.expectedTitle());
        Assert.assertEquals(article.getTitle(), MARS.expectedTitle());
        article.openTableOfContents().selectSection(MARS_SECTION);
        Assert.assertTrue(article.isSectionHeadingVisible(MARS_SECTION), MARS_SECTION);
    }
}
