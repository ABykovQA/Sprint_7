import io.qameta.allure.Description;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.equalTo;

public class CourierTest {

    CourierApi courierApi = new CourierApi();

    int id;

    @Test
    @DisplayName("Создание курьера все поля")
    @Description("Создаем 1 курьера, проверяем ответ")
    public void createCourierTest(){
        Courier testCourier = new Courier("Алёшка", "123123", "Алёшин");
        CourierApi courierApi = new CourierApi();
        Response response = courierApi.createCourierResponse(testCourier);
        response.then().assertThat().statusCode(201).and().body("ok", equalTo(true));
    }

    @Test
    @DisplayName("Создание 2-x одинаковых курьеров")
    @Description("Создаем 2-x одинаковых курьеров, проверяем ответ")
    public void createCloneCourierTest() {
        Courier testCourier = new Courier("Алёшка", "123123", "Алёшин");
        CourierApi courierApi = new CourierApi();
        Response response = courierApi.createCourierResponse(testCourier);
        Response response2 = courierApi.createCourierResponse(testCourier);
        response2.then().assertThat().statusCode(409).and().body("message", equalTo("Этот логин уже используется. Попробуйте другой."));
    }

    @Test
    @DisplayName("Создание курьера без логина")
    @Description("В Body login null")
    public void createCourierNoLoginTest() {
        Courier testCourier = new Courier("", "123123", "Алёшин");
        CourierApi courierApi = new CourierApi();
        Response response = courierApi.createCourierResponse(testCourier);
        response.then().assertThat().statusCode(400).and().body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }

    @Test
    @DisplayName("Создание курьера без password")
    @Description("В Body password null")
    public void createCourierNoPassTest() {
        Courier testCourier = new Courier("Алёшка", "", "Алёшин");
        CourierApi courierApi = new CourierApi();
        Response response = courierApi.createCourierResponse(testCourier);
        response.then().assertThat().statusCode(400).and().body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }

    @Test
    @DisplayName("Создание курьера без login password")
    @Description("В Body password and login null")
    public void createCourierNoLoginNoPassTest() {
        Courier testCourier = new Courier("Алёшка", "", "Алёшин");
        CourierApi courierApi = new CourierApi();
        Response response = courierApi.createCourierResponse(testCourier);
        response.then().assertThat().statusCode(400).and().body("message", equalTo("Недостаточно данных для создания учетной записи"));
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
