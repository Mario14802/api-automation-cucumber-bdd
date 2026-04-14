package stepdefinitions.auth;

import assertions.ResponseAssertions;
import context.ScenarioContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import models.auth.login.LoginRequest;
import models.auth.login.LoginResponse;
import services.auth.AuthServices;
import utils.testdata.AuthDataLoader;

public class LoginSteps {

    private final AuthServices authService;
    private final ScenarioContext context;

    public LoginSteps(ScenarioContext context, AuthServices authService) {
        this.authService = authService;
        this.context = context;
    }

    // Using TestDataResolver for login data
    @Given("the user prepares login request with {string} and {string}")
    public void theUserPreparesLoginRequestWith(String emailKey, String passwordKey) {
        // Resolve actual values using AuthDataResolver
        String email = AuthDataLoader.resolveEmail(emailKey);
        String password = AuthDataLoader.resolvePassword(passwordKey);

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

}