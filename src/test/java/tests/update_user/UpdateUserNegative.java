package tests.update_user;

import io.restassured.response.Response;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.ValueSource;
import reusables.ReusableMethods;
import utils.Utils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class UpdateUserNegative {
    public static final String FILE_PATH = "/home/infi/IdeaProjects/AutomationFramework/src/test/java/data/";

    @ParameterizedTest
    @ValueSource(ints = {1})
    public void updateIndividualNegative(int id) {
        String body = new Utils().updateIndividualNegative();
        Response response = new ReusableMethods().fetchPartialUpdateResponse(body, id, "admin", "Admin@123");

        assertEquals(response.getStatusCode(), 422);
        assertNotNull(response);
        new ReusableMethods().checkAssertsNested(response);
    }

//    @ParameterizedTest
//    @CsvFileSource(files = FILE_PATH + "")
//    @ValueSource(ints = {2, 3})
//    public void updateIndividualMultiplePositive() {
//
//    }

    @ParameterizedTest
    @ValueSource(ints = {6})
    public void updateCompleteNegative(int id) {
        String body = new Utils().updateCompleteNegative();
        Response response = new ReusableMethods().fetchPartialUpdateResponse(body, id, "admin", "Admin@123");

        assertEquals(response.getStatusCode(), 422);
        assertNotNull(response);
        new ReusableMethods().checkAssertsNested(response);

    }

    @ParameterizedTest
    @CsvFileSource(files = FILE_PATH + "UpdateUserNegative.csv")
    public void updateCompleteMultiplePositive(String name, String email, int age, int id) {
        String body = """
                {
                    "name": "%s",
                    "email": "%s",
                    "age": %d
                }
                """.formatted(name, email, age);

        Response response = new ReusableMethods().fetchCompleteUpdateResponse(body, id, "admin", "Admin@123");

        assertEquals(response.getStatusCode(), 422);
        assertNotNull(response);
        new ReusableMethods().checkAssertsNested(response);
    }
}
