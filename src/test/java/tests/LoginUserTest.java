package tests;

import api.ApiEndpoints;
import helpers.UserGenerator;
import models.User;
import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class LoginUserTest {

    @Test
    public void loginWithExistingUserTest() {

        User user = UserGenerator.createRandomUser();

        given()
                .header("Content-Type", "application/json")
                .body(user)
                .when()
                .post(ApiEndpoints.REGISTER)
                .then()
                .statusCode(200)
                .body("success", equalTo(true));

        given()
                .header("Content-Type", "application/json")
                .body(user)
                .when()
                .post(ApiEndpoints.LOGIN)
                .then()
                .log().all()
                .statusCode(200)
                .body("success", equalTo(true))
                .body("accessToken", notNullValue())
                .body("refreshToken", notNullValue());
    }

    @Test
    public void loginWithIncorrectDataTest() {

        Map<String, String> user = new HashMap<>();

        user.put("email", "wrong" + System.currentTimeMillis() + "@test.ru");
        user.put("password", "wrongPassword");

        given()
                .header("Content-Type", "application/json")
                .body(user)
                .when()
                .post(ApiEndpoints.LOGIN)
                .then()
                .log().all()
                .statusCode(401)
                .body("success", equalTo(false))
                .body("message", equalTo("email or password are incorrect"));
    }
}
