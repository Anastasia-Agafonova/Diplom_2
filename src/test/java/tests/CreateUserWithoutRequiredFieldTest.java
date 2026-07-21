package tests;

import org.junit.Test;
import api.ApiEndpoints;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class CreateUserWithoutRequiredFieldTest {

  @Test
    public void createUserWithoutEmailTest() {

        Map<String, String> user = new HashMap<>();
        user.put("password", "password");
        user.put("name", "Test User");

        given()
                .header("Content-Type", "application/json")
                .body(user)
                .when()
                .post(ApiEndpoints.REGISTER)
                .then()
                .log().all()
                .statusCode(403)
                .body("success", equalTo(false))
                .body("message", equalTo("Email, password and name are required fields"));
    }

    @Test
    public void createUserWithoutPasswordTest() {

        Map<String, String> user = new HashMap<>();
        user.put("email", "test" + System.currentTimeMillis() + "@test.ru");
        user.put("name", "Test User");

        given()
                .header("Content-Type", "application/json")
                .body(user)
                .when()
                .post(ApiEndpoints.REGISTER)
                .then()
                .log().all()
                .statusCode(403)
                .body("success", equalTo(false))
                .body("message", equalTo("Email, password and name are required fields"));
    }

    @Test
    public void createUserWithoutNameTest() {

        Map<String, String> user = new HashMap<>();
        user.put("email", "test" + System.currentTimeMillis() + "@test.ru");
        user.put("password", "password");

        given()
                .header("Content-Type", "application/json")
                .body(user)
                .when()
                .post(ApiEndpoints.REGISTER)
                .then()
                .log().all()
                .statusCode(403)
                .body("success", equalTo(false))
                .body("message", equalTo("Email, password and name are required fields"));
    }
}
