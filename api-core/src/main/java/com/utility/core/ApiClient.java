package com.utility.core;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class ApiClient {
    public Response sendRequest(String method, String url, Object body) {
        return RestAssured.given()
                .body(body)
                .when()
                .request(method, url);
    }
}
