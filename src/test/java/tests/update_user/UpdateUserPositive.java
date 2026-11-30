package tests.update_user;

import io.restassured.response.Response;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;
import reusables.ReusableMethods;
import utils.Utils;

public class UpdateUserPositive {
    public static final String FILE_PATH = "/home/infi/IdeaProjects/AutomationFramework/src/test/java/data/";

    @ParameterizedTest
    @ValueSource(ints = {1})
    public void updateIndividualPositive(int id) {
        String body = new Utils().updateIndividualPositive();

        Response response = new ReusableMethods().fetchPartialUpdateResponse(body, id, "admin", "Admin@123");

        assertEquals(response.getStatusCode(), 200);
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
    public void updateCompletePositive(int id) {
        String body = new Utils().updateCompletePositive();
        Response response = new ReusableMethods().fetchPartialUpdateResponse(body, id, "admin", "Admin@123");

        assertEquals(response.getStatusCode(), 200);
        assertNotNull(response);
        new ReusableMethods().checkAssertsNested(response);

    }

    @ParameterizedTest
    @CsvFileSource(files = FILE_PATH + "UpdateUserPositive.csv")
    public void updateCompleteMultiplePositive(String name, String email, int age, int id) {
        String body = """
                {
                    "name": "%s",
                    "email": "%s",
                    "age": %d
                }
                """.formatted(name, email, age);

        Response response = new ReusableMethods().fetchCompleteUpdateResponse(body, id, "admin", "Admin@123");

        assertEquals(response.getStatusCode(), 200);
        assertNotNull(response);
        new ReusableMethods().checkAssertsNested(response);


    }
}
