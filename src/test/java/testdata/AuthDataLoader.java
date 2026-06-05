package testdata;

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
        emails.put("empty", "");
        emails.put("malformed email", "not-an-email");
        emails.put("unknown email", "nobody.exists@example.com");
        emails.put("fresh email", "mario.atef720+" + System.currentTimeMillis() + "@gmail.com");
        // Passwords
        passwords.put("valid password", "M123456789@m");
        passwords.put("invalid password", "wrongPassword!");
        passwords.put("wrong password", "wrong");
        passwords.put("empty", "");
        passwords.put("weak password", "123");
        passwords.put("short password", "Ab1!");

        // Usernames
        usernames.put("new username", "mario123");
        usernames.put("existing username", "mario");
        usernames.put("unique username", "mariokk111");
        usernames.put("fresh username", "autouser" + System.currentTimeMillis());
        usernames.put("another new username", "newuser" + System.currentTimeMillis());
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