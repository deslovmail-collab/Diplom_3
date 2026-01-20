package com.stellar.burgers.api;

import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class UserApiClient {
    private static final String BASE_URL = "https://stellarburgers.education-services.ru";

    public Response createUser(String email, String password, String name) {
        return given()
                .header("Content-type", "application/json")
                .baseUri(BASE_URL)
                .body(String.format("{\"email\": \"%s\", \"password\": \"%s\", \"name\": \"%s\"}",
                        email, password, name))
                .when()
                .post("/api/auth/register");
    }

    public Response deleteUser(String accessToken) {
        return given()
                .header("Authorization", accessToken)
                .baseUri(BASE_URL)
                .when()
                .delete("/api/auth/user");
    }

    public Response loginUser(String email, String password) {
        return given()
                .header("Content-type", "application/json")
                .baseUri(BASE_URL)
                .body(String.format("{\"email\": \"%s\", \"password\": \"%s\"}", email, password))
                .when()
                .post("/api/auth/login");
    }
}