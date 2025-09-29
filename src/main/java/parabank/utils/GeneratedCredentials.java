package parabank.utils;

import lombok.Getter;

public class GeneratedCredentials {
    @Getter
    private static String username;
    @Getter
    private static String password;

    public static void setUsername(String username) {
        GeneratedCredentials.username = username;
    }

    public static void setPassword(String password) {
        GeneratedCredentials.password = password;
    }
}