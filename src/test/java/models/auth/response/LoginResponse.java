package models.auth.response;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true) // This tells Java: "Only map what I've defined, ignore the rest"
public class LoginResponse {
    private String token;
}
