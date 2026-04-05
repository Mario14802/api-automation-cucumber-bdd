package models.auth.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginRequest {
    @JsonProperty("username") // API expects "username"
    private String username;
    @JsonProperty("password") // API expects "password"
    private String password;
}
