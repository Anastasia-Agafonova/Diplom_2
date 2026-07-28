package api;

import io.restassured.response.ValidatableResponse;
import models.User;

import static io.restassured.RestAssured.given;

public class UserClient {

    public ValidatableResponse createUser(User user) {

        return given()
                .contentType("application/json")
                .body(user)
                .when()
                .post(ApiEndpoints.REGISTER)
                .then();
    }

    public ValidatableResponse loginUser(User user) {

        return given()
                .contentType("application/json")
                .body(user)
                .when()
                .post(ApiEndpoints.LOGIN)
                .then();
    }


    public ValidatableResponse deleteUser(String accessToken) {

        return given()
                .header("Authorization", accessToken)
                .when()
                .delete(ApiEndpoints.DELETE_USER)
                .then();
    }
}