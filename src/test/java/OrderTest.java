import io.qameta.allure.Description;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;


public class OrderTest {

    OrderApi orderApi;

    public static Object[][] orderData() {
        return new Object[][]{
                {"Димка", "Димкин", "Димовская 33", "Комсомольская", "89001234567", 11, "2020-06-06", "люблю целую", new String[] {"BLACK"}},
                {"Димка", "Димкин", "Димовская 33", "Комсомольская", "89001234567", 11, "2020-06-06", "люблю целую", new String[] {"GRAY"}},
                {"Димка", "Димкин", "Димовская 33", "Комсомольская", "89001234567", 11, "2020-06-06", "люблю целую", new String[] {"GRAY", "BLACK"}},
                {"Димка", "Димкин", "Димовская 33", "Комсомольская", "89001234567", 11, "2020-06-06", "люблю целую", new String[] {}}
        };
    }

    @ParameterizedTest
    @MethodSource("orderData")
    @DisplayName("Проверяем возможности заказа с разными цветами и возвращение track в body")
    public void createOrderTest(String firstName, String lastName, String address, String metroStation, String phone, int rentTime, String deliveryDate, String comment, String[] color){
        Order orderTest = new Order(firstName, lastName, address, metroStation, phone, rentTime, deliveryDate, comment, color);
        OrderApi orderApi = new OrderApi();
        Order order = orderApi.createOrder(orderTest);
        assertNotNull(order.getTrack());
    }

    @Test
    @DisplayName("Получение списка заказов")
    public void getOrderListTest(){
        OrderApi orderApi = new OrderApi();
        Response response = orderApi.getOrderList();
        assertEquals(200, response.statusCode());

    }
}
