package tests.create_user;

import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import reusables.ReusableMethods;
import utils.Utils;

public class CreateUserTestsPositive {
    private static final String FILE_PATH = "/home/infi/IdeaProjects/AutomationFramework/src/test/java/data/";

    @Test
    public void createIndividualUserPositive() {
        String body = new Utils().createUserIndividualPositive();
        Response response = new ReusableMethods().newUserResponse(body);
        System.out.println(response.getBody().asPrettyString());

//        Assertions.assertEquals(response.getStatusCode(), 200);
        new ReusableMethods().checkAssertsNested(response);

    }

    @ParameterizedTest
    @CsvFileSource(files = FILE_PATH + "CreateUserPositive.csv")
    public void createMultipleUserPositive(String name, String email, int age) {
        String body = """
                {
                    "name": "%s",
                    "email": "%s",
                    "age": %d
                }
                """.formatted(name, email, age);

        Response response = new ReusableMethods().newUserResponse(body);

        Assertions.assertEquals(response.getStatusCode(), 200);
        new ReusableMethods().checkAssertsNested(response);


    }
}
