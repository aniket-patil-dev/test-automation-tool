package tests.auth;

import auth.Auth;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class AuthNegative {
    @ParameterizedTest
    @CsvSource({
            "admin, admin"
    })
    public void AuthIndividualNegative(String username, String password) {
        String token = new Auth().fetchToken(username, password);

        assertNull(token);
    }

    @ParameterizedTest
    @CsvSource({
            "abc, abc",
            "password, password",
            "null, null"
    })
    public void AuthMultipleNegative(String username, String password) {
        AuthIndividualNegative(username, password);
    }
}
