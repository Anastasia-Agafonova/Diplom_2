package tests;

import api.ApiEndpoints;
import helpers.UserGenerator;
import models.User;
import org.junit.Test;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class CreateOrderTest {

    private String getAccessToken(User user) {

        return given()
                .header("Content-Type", "application/json")
                .body(user)
                .when()
                .post(ApiEndpoints.LOGIN)
                .then()
                .extract()
                .path("accessToken");
    }

    private Map<String, List<String>> createOrderBody(List<String> ingredients) {

        Map<String, List<String>> order = new HashMap<>();

        order.put("ingredients", ingredients);

        return order;
    }

// Создание заказа с авторизацией
    @Test
    public void createOrderWithAuthorizationTest() {

        User user = UserGenerator.createRandomUser();

        given()
                .header("Content-Type", "application/json")
                .body(user)
                .when()
                .post(ApiEndpoints.REGISTER)
                .then()
                .statusCode(200)
                .body("success", equalTo(true));

        String accessToken = getAccessToken(user);

        Map<String, List<String>> order =
                createOrderBody(
                        List.of("61c0c5a71d1f82001bdaaa6d")
                );
// Создаем заказ с токеном
        given()
                .header("Authorization", accessToken)
                .header("Content-Type", "application/json")
                .body(order)
                .when()
                .post(ApiEndpoints.CREATE_ORDER)
                .then()
                .log().all()
                .statusCode(200)
                .body("success", equalTo(true));
    }

// Создание заказа без авторизации
    @Test
    public void createOrderWithoutAuthorizationTest() {

        Map<String, List<String>> order =
                createOrderBody(
                        List.of("61c0c5a71d1f82001bdaaa6d")
                );

        given()
                .header("Content-Type", "application/json")
                .body(order)
                .when()
                .post(ApiEndpoints.CREATE_ORDER)
                .then()
                .log().all()
                .statusCode(200)
                .body("success", equalTo(true));
    }

// Создаем заказ с ингредиентами
    @Test
    public void createOrderWithIngredientsTest() {

        Map<String, List<String>> order =
                createOrderBody(
                        List.of(
                                "61c0c5a71d1f82001bdaaa6d",
                                "61c0c5a71d1f82001bdaaa6f"
                        )
                );

        given()
                .header("Content-Type", "application/json")
                .body(order)
                .when()
                .post(ApiEndpoints.CREATE_ORDER)
                .then()
                .log().all()
                .statusCode(200)
                .body("success", equalTo(true));
    }

// Создаем заказ без ингредиентов
    @Test
    public void createOrderWithoutIngredientsTest() {

        Map<String, List<String>> order =
                createOrderBody(
                        List.of()
                );

        given()
                .header("Content-Type", "application/json")
                .body(order)
                .when()
                .post(ApiEndpoints.CREATE_ORDER)
                .then()
                .log().all()
                .statusCode(400)
                .body("success", equalTo(false));
    }
// Создаем заказ с неверным хешем ингредиента
    @Test
    public void createOrderWithIncorrectIngredientHashTest() {

        Map<String, List<String>> order =
                createOrderBody(
                        List.of("123456789")
                );

        given()
                .header("Content-Type", "application/json")
                .body(order)
                .when()
                .post(ApiEndpoints.CREATE_ORDER)
                .then()
                .log().all()
                .statusCode(500);
    }
}
