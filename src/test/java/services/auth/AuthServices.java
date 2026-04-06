package services.auth;

import io.restassured.response.Response;
import models.auth.request.LoginRequest;
import models.auth.request.RegisterRequest;
import utils.RequestBuilder;

public class AuthServices {

    private static final String LOGIN_PATH = "/api/Auth/login";
    private static final String REGISTER_PATH = "/api/Auth/register";

    //  Login method
    public Response login(LoginRequest payload) {
        // Send request and return the server response
        return RequestBuilder.getRequest()
                .body(payload)            // attach login payload
                .log().all()              // log request details
                .post(LOGIN_PATH)         // send POST request
                .then()
                .log().all()              // log response details
                .extract().response();    // return Response object
    }

    // Register method
    public  Response register(RegisterRequest payload) {
        return RequestBuilder.getRequest()
                .body(payload)            // attach register payload
                .log().all()              // log request details
                .post(REGISTER_PATH)         // send POST request
                .then()
                .log().all()              // log response details
                .extract().response();    // return Response object
    }

}