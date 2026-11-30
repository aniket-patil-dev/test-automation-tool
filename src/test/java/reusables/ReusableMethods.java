package reusables;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import auth.Auth;

public class ReusableMethods {
    private static final String BASE_URL = "http://127.0.0.1:8000/";

    public Response newUserResponse(String data) {
        Response response = RestAssured
                .given()
                    .contentType("application/json")
                    .body(data)
                .when()
                    .post(BASE_URL + "users")
                .then()
                    .extract()
                    .response();

        return response;
    }

    public Response fetchAllUsersResponse() {
        Response response = RestAssured
                    .given()
                .when()
                    .get(BASE_URL + "users")
                .then()
                    .extract()
                    .response();

        return response;
    }

    public Response fetchUserResponse(int userId) {
        Response response = RestAssured
                .given()
                .when()
                    .get(BASE_URL + "users/" + userId)
                .then()
                    .extract()
                    .response();

        return response;
    }

    public Response fetchPartialUpdateResponse(String body, int id, String username, String password) {
        String token = new Auth().fetchToken(username, password);

        Response response = RestAssured
                .given()
                    .contentType(ContentType.JSON)
                .auth()
                .oauth2(token)
                    .body(body)
                .when()
                    .patch(BASE_URL + "users/" + id)
                .then()
                    .extract()
                    .response();

        return response;
    }

    public Response fetchCompleteUpdateResponse(String body, int id, String username, String password) {
        String token = new Auth().fetchToken(username, password);

        Response response = RestAssured
                .given()
                    .contentType(ContentType.JSON)
                .auth()
                .oauth2(token)
                    .body(body)
                .when()
                    .put(BASE_URL + "users/" + id)
                .then()
                    .extract()
                    .response();

        return response;
    }

    public Response deleteUser(int id, String username, String password) {
        String token = new Auth().fetchToken(username, password);

        Response response = RestAssured
                .given()
                    .auth()
                    .oauth2(token)
                .when()
                    .delete(BASE_URL + "users/" + id)
                .then()
                    .extract()
                    .response();

        return response;
    }

    public void checkAssertsNested(Response response) {
        String userName = response.jsonPath().getString("data.name");
        String userEmail = response.jsonPath().getString("data.email");
        String userAge = response.jsonPath().getString("data.age");

        new ReusableAsserts().fetchedUserData(userName, userEmail, userAge);
    }

    public void checkAssertsNormal(Response response) {
        String userName = response.jsonPath().getString("name");
        String userEmail = response.jsonPath().getString("email");
        String userAge = response.jsonPath().getString("age");

        new ReusableAsserts().fetchedUserData(userName, userEmail, userAge);
    }

}
