package tests.delete_user;

import io.restassured.response.Response;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import reusables.ReusableMethods;
import utils.CredUtil;
import utils.Credentials;

public class DeleteUserPositive {
    Credentials credentials = new CredUtil().getAdmin();
    String userName = credentials.getUserName();
    String password = credentials.getPassword();

    @ParameterizedTest
    @ValueSource(ints = {1})
    public void DeleteIndividualUserPositive(int id) {
        Response response = new ReusableMethods().deleteUser(id, userName, password);

        assertEquals(response.getStatusCode(), 200);
        assertNull(response.jsonPath().getString("data"));
    }

    @ParameterizedTest
    @ValueSource(ints = {2, 6, 4})
    public void DeleteMultipleUsersPositive(int id) {
        DeleteIndividualUserPositive(id);
    }
}
