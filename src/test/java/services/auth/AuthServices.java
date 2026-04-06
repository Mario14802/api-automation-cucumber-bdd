package services.auth;

import io.restassured.http.Method;
import io.restassured.response.Response;
import models.auth.login.LoginRequest;
import models.auth.register.RegisterRequest;
import services.BaseServices;
import utils.RequestBuilder;

import static io.restassured.RestAssured.post;

public class AuthServices extends BaseServices {

    private static final String LOGIN_PATH = "/api/Auth/login";
    private static final String REGISTER_PATH = "/api/Auth/register";


    // login method
    public Response login(LoginRequest payload) {
        return sendRequest(Method.POST, LOGIN_PATH, payload);
    }

    // register method
    public Response register(RegisterRequest payload) {
        return sendRequest(Method.POST, REGISTER_PATH, payload);
    }

}