package tests.delete_user;

import io.restassured.response.Response;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import reusables.ReusableMethods;
import utils.CredUtil;
import utils.Credentials;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class DeleteUserNegative {
    Credentials credentials = new CredUtil().getAdmin();
    String userName = credentials.getUserName();
    String password = credentials.getPassword();

    @ParameterizedTest
    @ValueSource(ints = {Integer.MAX_VALUE})
    public void DeleteIndividualUserNegative(int id) {
        Response response = new ReusableMethods().deleteUser(id, userName, password);

        assertEquals(response.getStatusCode(), 404);
        assertNull(response.jsonPath().getString("data"));
    }

    @ParameterizedTest
    @ValueSource(ints = {Integer.MAX_VALUE, Integer.MIN_VALUE, 1})
    public void DeleteMultipleUsersNegative(int id) {
        DeleteIndividualUserNegative(id);
    }
}
