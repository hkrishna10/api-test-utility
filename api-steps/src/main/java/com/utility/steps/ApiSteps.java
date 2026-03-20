package com.utility.steps;

import io.cucumber.java.en.*;
import com.utility.core.ApiClient;
import io.restassured.response.Response;

public class ApiSteps {

    private ApiClient client = new ApiClient();
    private Response response;
    private String url;
    private String body;

    @Given("I set endpoint {string}")
    public void setEndpoint(String endpoint) {
        this.url = endpoint;
    }

    @Given("I set request body")
    public void setBody(String body) {
        this.body = body;
    }

    @When("I send {string} request")
    public void sendRequest(String method) {
        response = client.sendRequest(method, url, body);
    }

    @Then("status should be {int}")
    public void validateStatus(int status) {
        if (response.getStatusCode() != status) {
            throw new AssertionError("Invalid status");
        }
    }
}
