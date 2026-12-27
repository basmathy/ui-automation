package me.basmathy.uiautomation.tests.api;

import io.restassured.common.mapper.TypeRef;
import io.restassured.http.ContentType;
import java.util.List;
import me.basmathy.uiautomation.configuration.TestConfiguration;
import me.basmathy.uiautomation.models.Post;
import me.basmathy.uiautomation.utils.PostApiClient;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class PostApiTest {
    private PostApiClient client;

    @BeforeClass(alwaysRun = true)
    public void createClient() {
        client = new PostApiClient(TestConfiguration.api());
    }

    @Test(groups = "api")
    public void shouldReturnPostById() {
        var response = client.getPost(1);
        response.then().statusCode(200).contentType(ContentType.JSON);
        Post post = response.as(Post.class);
        Assert.assertEquals(post.id(), 1);
        Assert.assertEquals(post.userId(), 1);
        Assert.assertNotNull(post.title(), "Missing post title");
        Assert.assertFalse(post.title().isBlank(), "Empty post title");
        Assert.assertNotNull(post.body(), "Missing post body");
        Assert.assertFalse(post.body().isBlank(), "Empty post body");
    }

    @Test(groups = "api")
    public void shouldFilterPostsByUser() {
        var response = client.getPostsByUser(1);
        response.then().statusCode(200).contentType(ContentType.JSON);
        List<Post> posts = response.as(new TypeRef<List<Post>>() {});
        Assert.assertFalse(posts.isEmpty(), "Expected posts for user 1");
        for (Post post : posts) {
            Assert.assertEquals(post.userId(), 1, "Unexpected author of post " + post.id());
        }
    }
}
