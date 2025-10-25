import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CourierTest {

    CourierApi courierApi = new CourierApi();

    int id;

    @Test
    @DisplayName("Создание курьера все поля")
    @Description("Создаем 1 курьера, проверяем ответ")
    @Step("Создание курьера, возвращает ok: true ")
    public void createCourierTest(){
        Courier testCourier = new Courier("Алёшка", "123123", "Алёшин");
        CourierApi courierApi = new CourierApi();
        Courier courier = courierApi.createCourier(testCourier);
        assertEquals(true, courier.isOk());
    }

    @Test
    @DisplayName("Создание 2-x одинаковых курьеров")
    @Description("Создаем 2-x одинаковых курьеров, проверяем ответ")
    @Step("Невозможность 2-х идентичных курьеров")
    public void createCloneCourierTest() {
        Courier testCourier = new Courier("Алёшка", "123123", "Алёшин");
        CourierApi courierApi = new CourierApi();
        Courier courier = courierApi.createCourier(testCourier);
        Courier courier2 = courierApi.createCourier(testCourier);
        assertEquals("Этот логин уже используется. Попробуйте другой.", courier2.getMessage());

    }

    @Test
    @DisplayName("Создание курьера без логина")
    @Description("В Body login null")
    @Step("Ошибка недостаточно данных")
    public void createCourierNoLoginTest() {
        Courier testCourier = new Courier("", "123123", "Алёшин");
        CourierApi courierApi = new CourierApi();
        Courier courier = courierApi.createCourier(testCourier);
        assertEquals("Недостаточно данных для создания учетной записи", courier.getMessage());

    }

    @Test
    @DisplayName("Создание курьера без password")
    @Description("В Body password null")
    @Step("Ошибка недостаточно данных")
    public void createCourierNoPassTest() {
        Courier testCourier = new Courier("Алёшка", "", "Алёшин");
        CourierApi courierApi = new CourierApi();
        Courier courier = courierApi.createCourier(testCourier);
        assertEquals("Недостаточно данных для создания учетной записи", courier.getMessage());

    }

    @Test
    @DisplayName("Создание курьера без login password")
    @Description("В Body password and login null")
    @Step("Ошибка недостаточно данных")
    public void createCourierNoLoginNoPassTest() {
        Courier testCourier = new Courier("Алёшка", "", "Алёшин");
        CourierApi courierApi = new CourierApi();
        Courier courier = courierApi.createCourier(testCourier);
        assertEquals("Недостаточно данных для создания учетной записи", courier.getMessage());

    }

    @AfterEach
    public void tearDown() {
        Courier testCourier = new Courier("Алёшка", "123123", "Алёшин");
        CourierApi courierApi = new CourierApi();
        Courier courier = courierApi.authCourier(testCourier);
        id = courier.getId();
        courierApi.deleteCourier(id);
    }
}
