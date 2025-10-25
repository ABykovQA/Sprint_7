import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;



public class CourierAuthTest {

    Courier courierTest = new Courier("Алёшка", "123123", "Алёшин");

    CourierApi courierApi;

    int id;

    @Test
    @DisplayName("Auth courier + id NotNull")
    @Description("Создали стандартного курьера, после авторизации проверили выдачу id")
    @Step("Normal auth")
    public void authCouried(){
        CourierApi courierApi = new CourierApi();
        Courier createCourier = courierApi.createCourier(courierTest);
        Courier courier = courierApi.authCourier(courierTest);
        assertNotNull(courier.getId());
    }

    @Test
    @DisplayName("Auth courier Not pass")
    @Description("Получаем ошибку не указав пароль при auth")
    @Step("Fail auth Not pass")
    public void authNotPassCouried(){
        CourierApi courierApi = new CourierApi();
        Courier createCourier = courierApi.createCourier(courierTest);
        Courier notPassCourier = new Courier("Алёшка", "", "Алёшин");
        Courier courier = courierApi.authCourier(notPassCourier);
        assertEquals("Недостаточно данных для входа", courier.getMessage());
    }

    @Test
    @DisplayName("Auth courier Not login")
    @Description("Получаем ошибку не указав login при auth")
    @Step("Fail auth Not login")
    public void authNotLoginCouried(){
        CourierApi courierApi = new CourierApi();
        Courier createCourier = courierApi.createCourier(courierTest);
        Courier notPassCourier = new Courier("", "123123", "Алёшин");
        Courier courier = courierApi.authCourier(notPassCourier);
        assertEquals("Недостаточно данных для входа", courier.getMessage());
    }

    @Test
    @DisplayName("Auth courier с неверным login")
    @Description("Получаем ошибку указав неверный login при auth")
    @Step("неверный login при auth")
    public void authFailLoginCouried(){
        CourierApi courierApi = new CourierApi();
        Courier createCourier = courierApi.createCourier(courierTest);
        Courier notPassCourier = new Courier("Алёшка2", "123123", "Алёшин");
        Courier courier = courierApi.authCourier(notPassCourier);
        assertEquals("Учетная запись не найдена", courier.getMessage());
    }

    @Test
    @DisplayName("Auth courier с неверным pass")
    @Description("Получаем ошибку указав неверный pass при auth")
    @Step("неверный pass при auth")
    public void authFailPassCouried(){
        CourierApi courierApi = new CourierApi();
        Courier createCourier = courierApi.createCourier(courierTest);
        Courier notPassCourier = new Courier("Алёшка", "1231231", "Алёшин");
        Courier courier = courierApi.authCourier(notPassCourier);
        assertEquals("Учетная запись не найдена", courier.getMessage());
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
