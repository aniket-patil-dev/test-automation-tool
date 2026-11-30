package tests.delete_user;

import io.restassured.response.Response;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import reusables.ReusableMethods;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class DeleteUserNegative {
    @ParameterizedTest
    @ValueSource(ints = {Integer.MAX_VALUE})
    public void DeleteIndividualUserNegative(int id) {
        Response response = new ReusableMethods().deleteUser(id, "admin", "Admin@123");

        assertEquals(response.getStatusCode(), 404);
        assertNull(response.jsonPath().getString("data"));
    }

    @ParameterizedTest
    @ValueSource(ints = {Integer.MAX_VALUE, Integer.MIN_VALUE, 1})
    public void DeleteMultipleUsersNegative(int id) {
        DeleteIndividualUserNegative(id);
    }
}
