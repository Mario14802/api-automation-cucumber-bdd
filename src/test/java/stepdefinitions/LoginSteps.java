package stepdefinitions;

import assertions.ResponseAssertions;
import context.ScenarioContext;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import models.auth.request.LoginRequest;
import models.auth.response.LoginResponse;
import services.auth.AuthServices;

public class LoginSteps {

    private final AuthServices authService = new AuthServices();
    private final ScenarioContext context;

    public LoginSteps(ScenarioContext context) {
        this.context = context;
    }

    // Fixed: Using {string} to capture the data from the Examples table
    @Given("the user prepares login request with {string} and {string}")
    public void theUserPreparesLoginRequestWith(String email, String password) {
        LoginRequest request = new LoginRequest(email, password);
        context.set("loginRequest", request);
    }

    @When("the user sends a POST request to login")
    public void sendLoginRequest() {
        LoginRequest request = (LoginRequest) context.get("loginRequest");
        Response response = authService.login(request);
        context.set("loginResponse", response);

        // Extract token only on success
        if (response.getStatusCode() == 200) {
            LoginResponse loginResponse = ResponseAssertions.extractAs(response, LoginResponse.class);
            context.set("token", loginResponse.getToken());
        }
    }

    @Then("the response status should be {int}")
    public void validateStatusCode(int expectedStatus) {
        Response response = (Response) context.get("loginResponse");
        ResponseAssertions.assertStatusCode(response, expectedStatus);
    }
/*
    @And("the response should contain {string}")
    public void theResponseShouldContain(String expectedMessage) {
        Response response = (Response) context.get("loginResponse");
        String actualMessage = response.jsonPath().getString("message");

        if (actualMessage == null || !actualMessage.contains(expectedMessage)) {
            throw new AssertionError("Expected message to contain '" + expectedMessage +
                    "' but got '" + actualMessage + "'");
        }
    }*/

}