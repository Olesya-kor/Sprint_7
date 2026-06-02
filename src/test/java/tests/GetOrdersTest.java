package tests;

import client.OrderClient;
import org.junit.Test;

import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.hamcrest.Matchers.instanceOf;
import static org.hamcrest.Matchers.notNullValue;

public class GetOrdersTest {
    private final OrderClient orderClient = new OrderClient();

    @Test
    public void ordersListCanBeReceived() {
        orderClient.getOrders()
                .then()
                .statusCode(200)
                .body("orders", notNullValue())
                .body("orders", instanceOf(java.util.List.class))
                .body("orders.size()", greaterThanOrEqualTo(0));
    }
}