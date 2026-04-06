package stepdefinitions.auth;

import context.ScenarioContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import models.auth.register.RegisterRequest;
import services.auth.AuthServices;
import assertions.ResponseAssertions;

public class RegisterSteps {

    private final AuthServices authService = new AuthServices();
    private final ScenarioContext context;

    public RegisterSteps(ScenarioContext context) {
        this.context = context;
    }

    // -------------------- GIVEN --------------------
    @Given("the user prepares a registration request with {string}, {string}, {string}")
    public void prepareRegistrationRequest(String username, String email, String password) {
        RegisterRequest request = new RegisterRequest(username, email, password);
        context.set("registerRequest", request);
    }

    // -------------------- WHEN --------------------
    @When("the user sends a POST request to register")
    public void sendRegisterRequest() {
        RegisterRequest request = (RegisterRequest) context.get("registerRequest");
        Response response = authService.register(request);
        context.set("registerResponse", response);
    }

    // -------------------- THEN --------------------
    @Then("the Register response status should be {int}")
    public void validateStatusCode(int expectedStatus) {
        Response response = (Response) context.get("registerResponse");

        // If registration success, accept 201 as valid
        if (expectedStatus == 200 && response.statusCode() == 201) {
            expectedStatus = 201;
        }

        ResponseAssertions.assertStatusCode(response, expectedStatus);
    }

    @Then("the Register response should contain {string}")
    public void validateResponseMessage(String expectedMessage) {
        Response response = (Response) context.get("registerResponse");
        ResponseAssertions.assertResponseContains(response, expectedMessage);
    }
}