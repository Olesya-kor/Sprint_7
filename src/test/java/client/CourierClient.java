package client;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import model.Courier;
import model.CourierCredentials;

import static io.restassured.RestAssured.given;
import static utils.Urls.*;

public class CourierClient {
    @Step("Create courier")
    public Response createCourier(Courier courier) {
        return given()
                .baseUri(BASE_URL)
                .header("Content-type", "application/json")
                .body(courier)
                .post(COURIER);
    }

    @Step("Login courier")
    public Response loginCourier(CourierCredentials credentials) {
        return given()
                .baseUri(BASE_URL)
                .header("Content-type", "application/json")
                .body(credentials)
                .post(COURIER_LOGIN);
    }

    @Step("Delete courier")
    public Response deleteCourier(int courierId) {
        return given()
                .baseUri(BASE_URL)
                .delete(COURIER + "/" + courierId);
    }
}