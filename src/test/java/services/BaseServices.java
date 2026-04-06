package services;

import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import utils.RequestBuilder;

public class BaseServices {

    protected Response sendRequest(Method method, String path, Object body) {
        return prepareRequest(method, body)
                .request(method, path)
                .then()
                .extract().response();
    }

    private RequestSpecification prepareRequest(Method method, Object body) {
        var request = RequestBuilder.getRequest();

        switch (method) {
            case POST:
            case PUT:
            case PATCH:
                if (body != null) request.body(body);
                break;

            case GET:
            case DELETE:
                // no body
                break;
        }

        return request;
    }
}