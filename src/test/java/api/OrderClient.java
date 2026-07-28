package api;

import io.restassured.response.ValidatableResponse;
import model.OrderRequest;
import static io.restassured.RestAssured.given;

public class OrderClient {

    private static final String CREATE_ORDER_PATH = "/api/orders";

    public ValidatableResponse createOrder(OrderRequest orderRequest, String token) {
        return given()
                .header("Content-type", "application/json")
                .header("Authorization", token)
                .body(orderRequest)
                .when()
                .post(ApiEndpoints.CREATE_ORDER)
                .then();
    }

    public ValidatableResponse createOrderWithoutAuthorization(OrderRequest orderRequest) {
        return given()
                .header("Content-type", "application/json")
                .body(orderRequest)
                .when()
                .post(ApiEndpoints.CREATE_ORDER)
                .then();
    }
}