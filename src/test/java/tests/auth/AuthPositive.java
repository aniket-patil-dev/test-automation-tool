package tests.auth;

import auth.Auth;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class AuthPositive {
    @ParameterizedTest
    @CsvSource({
            "admin, Admin@123"
    })
    public void AuthIndividualPositive(String username, String password) {
        String token = new Auth().fetchToken(username, password);

        assertNotNull(token);
    }

    @ParameterizedTest
    @CsvSource({
            "staff, Staff@123",
            "manager, Manager@123"
    })
    public void AuthMultiplePositive(String username, String password) {
        AuthIndividualPositive(username, password);
    }
}
