package tests;

import client.CourierClient;
import model.Courier;
import model.CourierCredentials;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;
import static utils.TestData.*;

public class LoginCourierTest {
    private final CourierClient courierClient = new CourierClient();
    private Courier courier;

    @Before
    public void setUp() {
        courier = getRandomCourier();
        courierClient.createCourier(courier);
    }

    @After
    public void cleanUp() {
        Integer id = courierClient.loginCourier(CourierCredentials.from(courier))
                .then()
                .extract()
                .path("id");

        if (id != null) {
            courierClient.deleteCourier(id);
        }
    }

    @Test
    public void courierCanLogin() {
        courierClient.loginCourier(CourierCredentials.from(courier))
                .then()
                .statusCode(200)
                .body("id", notNullValue());
    }

    @Test
    public void courierCannotLoginWithWrongPassword() {
        courierClient.loginCourier(getCredentialsWithWrongPassword(courier))
                .then()
                .statusCode(404)
                .body("message", equalTo(ACCOUNT_NOT_FOUND_MESSAGE));
    }

    @Test
    public void courierCannotLoginWithWrongLogin() {
        courierClient.loginCourier(getCredentialsWithWrongLogin(courier))
                .then()
                .statusCode(404)
                .body("message", equalTo(ACCOUNT_NOT_FOUND_MESSAGE));
    }

    @Test
    public void courierCannotLoginWithoutLogin() {
        courierClient.loginCourier(getCredentialsWithoutLogin(courier))
                .then()
                .statusCode(400)
                .body("message", equalTo(NOT_ENOUGH_DATA_FOR_LOGIN_MESSAGE));
    }

    @Test
    public void notExistingCourierCannotLogin() {
        courierClient.loginCourier(getNotExistingCourierCredentials())
                .then()
                .statusCode(404)
                .body("message", equalTo(ACCOUNT_NOT_FOUND_MESSAGE));
    }
}
