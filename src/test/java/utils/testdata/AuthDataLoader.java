package utils.testdata;

import java.util.HashMap;
import java.util.Map;

public class AuthDataLoader {

    private static final Map<String, String> emails = new HashMap<>();
    private static final Map<String, String> passwords = new HashMap<>();
    private static final Map<String, String> usernames = new HashMap<>();

    static {
        // Emails
        emails.put("valid email", "mario.atef720@gmail.com");
        emails.put("confirmed email", "mario.atef720@gmail.com");
        emails.put("unconfirmed email", "example123@gmail.com");
        emails.put("existing email", "mario.atef720@gmail.com");
        emails.put("invalid email", "invalid email");
        emails.put("example email", "example.email@gmail.com");
        emails.put("new valid email", "mero.elking72@gmail.com");
        // Passwords
        passwords.put("valid password", "M123456789@m");
        passwords.put("wrong password", "wrong");

        // Usernames
        usernames.put("new username", "mario123");
        usernames.put("existing username", "mario");
        usernames.put("unique username", "mariokk111");
        usernames.put("another new username", "newuser");
    }

    public static String resolveEmail(String key) {
        return emails.getOrDefault(key, key); // fallback to key if not found
    }

    public static String resolvePassword(String key) {
        return passwords.getOrDefault(key, key);
    }

    public static String resolveUsername(String key) {
        return usernames.getOrDefault(key, key);
    }
}