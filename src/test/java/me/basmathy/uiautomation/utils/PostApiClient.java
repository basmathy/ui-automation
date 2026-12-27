package me.basmathy.uiautomation.utils;

import io.restassured.RestAssured;
import io.restassured.config.HttpClientConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import me.basmathy.uiautomation.configuration.TestConfiguration;

public final class PostApiClient {
    private final String baseUrl;
    private final RestAssuredConfig config;

    public PostApiClient(TestConfiguration.Api settings) {
        baseUrl = settings.baseUrl().toString();
        int millis = Math.toIntExact(settings.timeout().toMillis());
        config = RestAssuredConfig.config().httpClient(HttpClientConfig.httpClientConfig()
                .setParam("http.connection.timeout", millis)
                .setParam("http.socket.timeout", millis)
                .setParam("http.conn-manager.timeout", (long) millis));
    }

    private RequestSpecification request() {
        return RestAssured.given().baseUri(baseUrl).config(config);
    }

    public Response getPost(int id) {
        return request().get("/posts/{id}", id);
    }

    public Response getPostsByUser(int userId) {
        return request().queryParam("userId", userId).get("/posts");
    }
}
