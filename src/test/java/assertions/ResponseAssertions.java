package assertions;

import io.restassured.response.Response;
import models.auth.response.LoginResponse;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ResponseAssertions {

    public static void assertStatusCode(Response response, int expectedCode) {
        assertEquals(expectedCode, response.statusCode(),
                "Expected status code " + expectedCode + " but got " + response.statusCode());
    }

    public static <T> T extractBodyAs(Response response, Class<T> clazz) {
        return response.as(clazz);
    }

    public static LoginResponse extractAs(Response response, Class<LoginResponse> loginResponseClass) {
        return response.as(loginResponseClass);
    }

    // ------------------- NEW METHOD -------------------
    public static void assertResponseContains(Response response, String expectedMessage) {
        String actualMessage = null;

        // Try to get "message" field (success responses)
        try {
            actualMessage = response.jsonPath().getString("message");
        } catch (Exception ignored) {}

        // If null, try to get "errors" map (validation errors)
        if (actualMessage == null) {
            try {
                Map<String, List<String>> errors = response.jsonPath().getMap("errors");
                if (errors != null && !errors.isEmpty()) {
                    actualMessage = String.join(", ", errors.values().stream()
                            .flatMap(List::stream)
                            .toList());
                }
            } catch (Exception ignored) {}
        }

        if (actualMessage == null) {
            throw new AssertionError("Response does not contain any 'message' or 'errors'");
        }

        if (!actualMessage.contains(expectedMessage)) {
            throw new AssertionError(
                    "Expected response message to contain: \"" + expectedMessage + "\" but was: \"" + actualMessage + "\""
            );
        }
    }
}