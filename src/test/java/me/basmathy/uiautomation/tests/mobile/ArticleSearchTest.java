package me.basmathy.uiautomation.tests.mobile;

import me.basmathy.uiautomation.models.ArticleSearchCase;
import me.basmathy.uiautomation.providers.ArticleDataProvider;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ArticleSearchTest extends BaseMobileTest {
    @Test(groups = "mobile", dataProvider = "articles", dataProviderClass = ArticleDataProvider.class)
    public void shouldFindArticleByTitle(ArticleSearchCase article) {
        var search = homeScreen.openSearch().enterQuery(article.query());
        Assert.assertTrue(search.hasResultWithTitle(article.expectedTitle()), article.expectedTitle());
    }
}
