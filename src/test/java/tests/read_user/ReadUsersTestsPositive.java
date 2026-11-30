package tests.read_user;

import io.restassured.response.Response;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;
import reusables.ReusableMethods;

public class ReadUsersTestsPositive {
    @Test
    public void getAllUsersPositive() {
        Response response = new ReusableMethods().fetchAllUsersResponse();

        assertTrue(response.statusCode() == 200);
        assertNotNull(response);
    }

    @ParameterizedTest
    @CsvSource({
            "1", "3"
    })
    void getUserPositive(int userId) {
        Response response = new ReusableMethods().fetchUserResponse(userId);
        System.out.println(response.getBody().asPrettyString());

        assertTrue(response.statusCode() == 200);
        assertNotNull(response);
        new ReusableMethods().checkAssertsNormal(response);
    }
}
