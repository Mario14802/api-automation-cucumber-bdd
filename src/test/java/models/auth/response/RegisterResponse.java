package models.auth.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data // used to create setters and getters for all the fields, toString, equals, and hashCode methods
@AllArgsConstructor

public class RegisterResponse {
    @JsonProperty ("message")
    private String message;
    @JsonProperty ("id")
    private String id;
    @JsonProperty("email")
    private String email;
    @JsonProperty("username")
    private String username;
    @JsonProperty("isPremium")
    private boolean isPremium;
}
