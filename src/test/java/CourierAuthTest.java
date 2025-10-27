import io.qameta.allure.Description;

import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.core.IsNull.notNullValue;



public class CourierAuthTest {

    CourierApi courierApi;

    int id;

    Courier courierTest = new Courier("Алёшка", "123123", "Алёшин");

    Courier notPassCourier = new Courier("Алёшка", "", "Алёшин");

    Courier notLogCourier = new Courier("", "123123", "Алёшин");

    Courier failLogCourier = new Courier("Алёшка2", "123123", "Алёшин");

    Courier failPassCourier = new Courier("Алёшка", "1231231", "Алёшин");



    @Test
    @DisplayName("Auth courier + id NotNull")
    @Description("Создали стандартного курьера, после авторизации проверили выдачу id")
    public void authCouried(){
        CourierApi courierApi = new CourierApi();
        Courier createCourier = courierApi.createCourier(courierTest);
        Response response = courierApi.authCourierResponse(courierTest);
        response.then().assertThat().statusCode(200).and().body("id", notNullValue());
    }

    @Test
    @DisplayName("Auth courier Not pass")
    @Description("Получаем ошибку не указав пароль при auth")
    public void authNotPassCouried(){
        CourierApi courierApi = new CourierApi();
        Courier createCourier = courierApi.createCourier(courierTest);
        Response response = courierApi.authCourierResponse(notPassCourier);
        response.then().assertThat().statusCode(400).and().body("message", equalTo("Недостаточно данных для входа"));
    }

    @Test
    @DisplayName("Auth courier Not login")
    @Description("Получаем ошибку не указав login при auth")
    public void authNotLoginCouried(){
        CourierApi courierApi = new CourierApi();
        Courier createCourier = courierApi.createCourier(courierTest);
        Response response = courierApi.authCourierResponse(notLogCourier);
        response.then().assertThat().statusCode(400).and().body("message", equalTo("Недостаточно данных для входа"));
    }

    @Test
    @DisplayName("Auth courier с неверным login")
    @Description("Получаем ошибку указав неверный login при auth")
    public void authFailLoginCouried(){
        CourierApi courierApi = new CourierApi();
        Courier createCourier = courierApi.createCourier(courierTest);
        Response response = courierApi.authCourierResponse(failLogCourier);
        response.then().assertThat().statusCode(404).and().body("message", equalTo("Учетная запись не найдена"));
    }

    @Test
    @DisplayName("Auth courier с неверным pass")
    @Description("Получаем ошибку указав неверный pass при auth")
    public void authFailPassCouried(){
        CourierApi courierApi = new CourierApi();
        Courier createCourier = courierApi.createCourier(courierTest);
        Response response = courierApi.authCourierResponse(failPassCourier);
        response.then().assertThat().statusCode(404).and().body("message", equalTo("Учетная запись не найдена"));
//        Соответствует документации, но информативность ответа как в нулевых блин
    }


    @AfterEach
    public void tearDown(){
        CourierApi courierApi = new CourierApi();
        Courier courier = courierApi.authCourier(courierTest);
        id = courier.getId();
        courierApi.deleteCourier(id);

    }


}
