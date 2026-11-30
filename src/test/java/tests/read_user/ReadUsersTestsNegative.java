package tests.read_user;

import io.restassured.response.Response;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import reusables.ReusableMethods;

import static org.junit.jupiter.api.Assertions.*;

public class ReadUsersTestsNegative {
    @Test
    public void getAllUsersNegative() {
        Response response = new ReusableMethods().fetchAllUsersResponse();

        assertNotEquals(response.statusCode(), 200);
        assertNotNull(response);
    }

    @ParameterizedTest
    @CsvSource({
            "-1", "10000"
    })
    void getUserNegative(int userId) {
        Response response = new ReusableMethods().fetchUserResponse(userId);

        assertTrue(response.statusCode() == 200);
        assertNotNull(response);
        new ReusableMethods().checkAssertsNested(response);
    }
}
