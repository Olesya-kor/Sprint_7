package utils;

import model.Courier;
import model.CourierCredentials;

import java.util.UUID;

public class TestData {
    public static final String BASE_LOGIN = "rjhybnwrfz";
    public static final String PASSWORD = "7157";
    public static final String FIRST_NAME = "jktcz";
    public static final String WRONG_PASSWORD = "wrong_7157";

    public static final String DUPLICATE_LOGIN_MESSAGE = "Этот логин уже используется. Попробуйте другой.";
    public static final String NOT_ENOUGH_DATA_FOR_CREATE_MESSAGE = "Недостаточно данных для создания учетной записи";
    public static final String NOT_ENOUGH_DATA_FOR_LOGIN_MESSAGE = "Недостаточно данных для входа";
    public static final String ACCOUNT_NOT_FOUND_MESSAGE = "Учетная запись не найдена";

    public static Courier getRandomCourier() {
        return new Courier(BASE_LOGIN + "_" + UUID.randomUUID(), PASSWORD, FIRST_NAME);
    }

    public static Courier getCourierWithoutLogin() {
        return new Courier(null, PASSWORD, FIRST_NAME);
    }

    public static Courier getCourierWithoutPassword() {
        return new Courier(BASE_LOGIN + "_" + UUID.randomUUID(), null, FIRST_NAME);
    }

    public static CourierCredentials getCredentialsWithWrongLogin(Courier courier) {
        return new CourierCredentials(courier.getLogin() + "_wrong", courier.getPassword());
    }

    public static CourierCredentials getCredentialsWithWrongPassword(Courier courier) {
        return new CourierCredentials(courier.getLogin(), WRONG_PASSWORD);
    }

    public static CourierCredentials getCredentialsWithoutLogin(Courier courier) {
        return new CourierCredentials(null, courier.getPassword());
    }

    public static CourierCredentials getNotExistingCourierCredentials() {
        return new CourierCredentials(BASE_LOGIN + "_not_existing_" + UUID.randomUUID(), PASSWORD);
    }
}
