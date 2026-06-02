package tests;

import client.OrderClient;
import model.Order;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Arrays;
import java.util.Collection;

import static org.hamcrest.Matchers.notNullValue;

@RunWith(Parameterized.class)
public class CreateOrderTest {
    private final String[] color;
    private final OrderClient orderClient = new OrderClient();

    public CreateOrderTest(String[] color) {
        this.color = color;
    }

    @Parameterized.Parameters
    public static Collection<Object[]> getColors() {
        return Arrays.asList(new Object[][]{
                {new String[]{"BLACK"}},
                {new String[]{"GREY"}},
                {new String[]{"BLACK", "GREY"}},
                {null}
        });
    }

    @Test
    public void orderCanBeCreatedWithDifferentColors() {
        orderClient.createOrder(new Order(color))
                .then()
                .statusCode(201)
                .body("track", notNullValue());
    }
}
