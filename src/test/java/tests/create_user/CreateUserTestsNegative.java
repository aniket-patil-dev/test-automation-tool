package tests.create_user;

import io.restassured.response.Response;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import reusables.ReusableMethods;
import utils.DataUtil;
import utils.FormatterUtil;

public class CreateUserTestsNegative {
    private static final String ROOT_SRC = "/home/infi/IdeaProjects/AutomationFramework/src/test/java/data/";

    @Test
    void createIndividualUserNegative() {
        String body = new DataUtil().createUserIndividualNegative();
        Response response = new ReusableMethods().newUserResponse(body);

        new ReusableMethods().checkAssertsNested(response);
    }

    @ParameterizedTest
    @CsvFileSource(files = ROOT_SRC + "CreateUserNegative.csv")
    void createMultipleUserNegative(String name, String email, int age) {
        String body = new FormatterUtil(name, email, age).getFormattedJsonString();
        Response response = new ReusableMethods().newUserResponse(body);

        new ReusableMethods().checkAssertsNested(response);
    }
}
