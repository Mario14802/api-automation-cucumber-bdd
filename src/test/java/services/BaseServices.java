package services;

import context.ScenarioContext;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import utils.RequestBuilder;

public abstract class BaseServices  {
    protected ScenarioContext context;

    public BaseServices(ScenarioContext context) {
        this.context = context;
    }

    protected Response sendRequest(Method method, String path, Object body, boolean requiresAuth) {

        String token = (String) context.get("token");

        RequestSpecification request = RequestBuilder.getRequest(token, requiresAuth);

        if (body != null &&
                (method == Method.POST || method == Method.PUT || method == Method.PATCH)) {
            request.body(body);
        }

        request.log().all();

        Response response = request.request(method, path);

        response.then().log().all();

        return response;
    }

}