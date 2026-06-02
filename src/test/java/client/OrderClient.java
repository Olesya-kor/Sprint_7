package client;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import model.Order;

import static io.restassured.RestAssured.given;
import static utils.Urls.*;

public class OrderClient {
    @Step("Create order")
    public Response createOrder(Order order) {
        return given()
                .baseUri(BASE_URL)
                .header("Content-type", "application/json")
                .body(order)
                .post(ORDERS);
    }

    @Step("Get orders list")
    public Response getOrders() {
        return given()
                .baseUri(BASE_URL)
                .get(ORDERS);
    }
}
