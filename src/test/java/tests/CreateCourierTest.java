package tests;

import client.CourierClient;
import model.Courier;
import model.CourierCredentials;
import org.junit.After;
import org.junit.Test;

import static org.hamcrest.Matchers.equalTo;
import static utils.TestData.*;

public class CreateCourierTest {
    private final CourierClient courierClient = new CourierClient();
    private Courier courier;

    @After
    public void cleanUp() {
        if (courier != null) {
            Integer id = courierClient.loginCourier(CourierCredentials.from(courier))
                    .then()
                    .extract()
                    .path("id");

            if (id != null) {
                courierClient.deleteCourier(id);
            }
        }
    }

    @Test
    public void courierCanBeCreated() {
        courier = getRandomCourier();

        courierClient.createCourier(courier)
                .then()
                .statusCode(201)
                .body("ok", equalTo(true));
    }

    @Test
    public void cannotCreateTwoSameCouriers() {
        courier = getRandomCourier();

        courierClient.createCourier(courier);

        courierClient.createCourier(courier)
                .then()
                .statusCode(409)
                .body("message", equalTo(DUPLICATE_LOGIN_MESSAGE));
    }

    @Test
    public void courierCannotBeCreatedWithoutLogin() {
        courierClient.createCourier(getCourierWithoutLogin())
                .then()
                .statusCode(400)
                .body("message", equalTo(NOT_ENOUGH_DATA_FOR_CREATE_MESSAGE));
    }

    @Test
    public void courierCannotBeCreatedWithoutPassword() {
        courierClient.createCourier(getCourierWithoutPassword())
                .then()
                .statusCode(400)
                .body("message", equalTo(NOT_ENOUGH_DATA_FOR_CREATE_MESSAGE));
    }
}