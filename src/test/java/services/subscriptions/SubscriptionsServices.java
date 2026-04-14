package services.subscriptions;

import context.ScenarioContext;
import io.restassured.http.Method;
import io.restassured.response.Response;
import models.subscriptions.initiate.SubscriptionsInitiateRequest;
import services.BaseServices;

public class SubscriptionsServices extends BaseServices {

    private static final String Subscriptionsintiate ="/api/subscriptions/initiate";


    // Constructor that matches BaseServices
    public SubscriptionsServices(ScenarioContext context) {
        super(context);
    }

    public Response response (SubscriptionsInitiateRequest request)
    {
        return sendRequest(Method.POST, Subscriptionsintiate, request,true) ;

    }

}
