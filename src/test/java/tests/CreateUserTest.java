package tests;

import api.ApiEndpoints;

import org.junit.Test;
import models.User;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import helpers.UserGenerator;

public class CreateUserTest {

    @Test
    public void createUniqueUserTest() {
        User user = UserGenerator.createRandomUser();

        given()
                .header("Content-Type", "application/json")
                .body(user)
                .when()
                .post(ApiEndpoints.REGISTER)
                .then()
                .log().all()
                .statusCode(200)
                .body("success", equalTo(true));
    }

    @Test
    public void createAlreadyRegisteredUserTest() {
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
                .header("Content-type", "application/json")
                .body(user)
                .when()
                .post(ApiEndpoints.REGISTER)
                .then()
                .log().all()
                .statusCode(403)
                .body("success", equalTo(false))
                .body("message", equalTo("User already exists"));
    }
}