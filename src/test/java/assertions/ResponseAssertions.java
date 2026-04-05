package assertions;

import io.restassured.response.Response;
import models.auth.response.LoginResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ResponseAssertions {


    public static void assertStatusCode(Response response, int expectedCode) {
        assertEquals(expectedCode, response.statusCode());
    }

    public static <T> T extractBodyAs(Response response, Class<T> clazz) {
        return response.as(clazz);
    }

    public static LoginResponse extractAs(Response response, Class<LoginResponse> loginResponseClass) {
        return response.as(loginResponseClass);
    }
}
