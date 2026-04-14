package stepdefinitions.auth;

import context.ScenarioContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import models.auth.register.RegisterRequest;
import services.auth.AuthServices;
import assertions.ResponseAssertions;
import utils.testdata.AuthDataLoader; // <-- new import

public class RegisterSteps {

    private final AuthServices authService;
    private final ScenarioContext context;

    public RegisterSteps(ScenarioContext context, AuthServices authService) {
        this.authService = authService;
        this.context = context;
    }

    // -------------------- GIVEN --------------------
    @Given("the user prepares a registration request with {string}, {string}, {string}")
    public void prepareRegistrationRequest(String usernameKey, String emailKey, String passwordKey) {
        // Resolve actual values from keys
        String username = AuthDataLoader.resolveUsername(usernameKey);
        String email = AuthDataLoader.resolveEmail(emailKey);
        String password = AuthDataLoader.resolvePassword(passwordKey);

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
        ResponseAssertions.assertStatusCode(response, expectedStatus);
    }

    @Then("the Register response should contain {string}")
    public void validateResponseMessage(String expectedMessage) {
        Response response = (Response) context.get("registerResponse");
        ResponseAssertions.assertResponseContains(response, expectedMessage);
    }
}