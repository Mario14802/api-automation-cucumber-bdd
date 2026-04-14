package stepdefinitions.subscriptions;

import context.ScenarioContext;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import models.subscriptions.initiate.SubscriptionsInitiateRequest;
import services.subscriptions.SubscriptionsServices;
import assertions.ResponseAssertions;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class InitiateSteps {

    private final SubscriptionsServices services;
    private final ScenarioContext context;

    public InitiateSteps(ScenarioContext context, SubscriptionsServices services) {
        this.services = services;
        this.context = context;
    }

    // -------------------- GIVEN --------------------
    @Given("I chose the plan that has {string} and the payment method which is {string}")
    public void choosePlanAndPaymentMethod(String planId, String paymentMethod) {
        SubscriptionsInitiateRequest request = new SubscriptionsInitiateRequest(planId, paymentMethod);
        context.set("initiateRequest", request);
    }

    @And("I may have a promotion code {string} if available")
    public void applyPromotionCodeIfAvailable(String promoCode) {
        SubscriptionsInitiateRequest request = (SubscriptionsInitiateRequest) context.get("initiateRequest");
        if (promoCode != null && !promoCode.isEmpty()) {
            request.setPromoCode(promoCode);
        }
        context.set("initiateRequest", request);
    }

    // -------------------- WHEN --------------------
    @When("I initiate the subscription")
    public void initiateSubscription() {
        SubscriptionsInitiateRequest request = (SubscriptionsInitiateRequest) context.get("initiateRequest");
        Response response = services.response(request);
        context.set("initiateResponse", response);

    }

    // -------------------- THEN --------------------
    @Then("the subscription response status should be {int}")
    public void validateSubscriptionStatus(int expectedStatus) {
        Response response = (Response) context.get("initiateResponse");
        ResponseAssertions.assertStatusCode(response, expectedStatus);
    }

    // -------------------- and --------------------
    @And("I should be directed to the payment gateway")
    public void shouldBeDirectedToPaymentGateway() {
        Response response = (Response) context.get("initiateResponse");
        // Check if response contains payment gateway URL or a flag
        if (response.getStatusCode() == 200) {
            String paymentUrl = response.asString(); // This will return the full URL string
            assertNotNull(paymentUrl);
            assertTrue(paymentUrl.startsWith("https://accept.paymob.com"));

        }
    }


}