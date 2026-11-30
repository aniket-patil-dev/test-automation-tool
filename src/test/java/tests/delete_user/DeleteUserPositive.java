package tests.delete_user;

import io.restassured.response.Response;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import reusables.ReusableMethods;

public class DeleteUserPositive {
    @ParameterizedTest
    @ValueSource(ints = {1})
    public void DeleteIndividualUserPositive(int id) {
        Response response = new ReusableMethods().deleteUser(id, "admin", "Admin@123");

        assertEquals(response.getStatusCode(), 200);
        assertNull(response.jsonPath().getString("data"));
    }

    @ParameterizedTest
    @ValueSource(ints = {2, 6, 4})
    public void DeleteMultipleUsersPositive(int id) {
        DeleteIndividualUserPositive(id);
    }
}
