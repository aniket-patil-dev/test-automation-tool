package auth;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class Auth {
    public static final String BASE_URL = "http://127.0.0.1:8000/";

    public String fetchToken(String username, String password) {
        return RestAssured
                .given()
                    .contentType(ContentType.URLENC)
                    .formParam("username", username)
                    .formParam("password", password)
                .when()
                    .post(BASE_URL + "login")
                .then()
                    .extract()
                    .path("access_token");

    }
}
