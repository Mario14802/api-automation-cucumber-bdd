package utils;

import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;


public class RequestBuilder {
    public static RequestSpecification getRequest(String token, boolean requiresAuth) {

        RequestSpecification request = given()
                .header("Content-Type", "application/json")
                .baseUri(ConfigManager.getConfig().baseUrl());

        if (requiresAuth && token != null && !token.isEmpty()) {
            request.header("Authorization", "Bearer " + token);
        }

        return request;
    }



}
