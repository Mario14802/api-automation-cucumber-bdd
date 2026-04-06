package models.auth.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
public class RegisterRequest {
    @JsonProperty("username") // API expects "username"
    private String username;
    @JsonProperty("email")
    private String email;
    @JsonProperty("password")
    private String password;

    /*
    @JsonProperty("confirmpassword")
    private String confirmPassword;
*/
}
