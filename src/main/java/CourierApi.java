import io.qameta.allure.Step;
import io.restassured.response.Response;


public class CourierApi extends BaseHttpClient {

    public final String createCourier = "/api/v1/courier";

    public final String authCourier = "/api/v1/courier/login";


    @Step("Создание нового курьера")
    public Courier createCourier(Courier courier) {
        Response response = doPostRequest(createCourier, courier);
        return response.body().as(Courier.class);
    }

    @Step("Создание нового курьера Response")
    public Response createCourierResponse(Courier courier) {
        Response response = doPostRequest(createCourier, courier);
        return response;
    }

    @Step("Авторизация курьера")
    public Courier authCourier(Courier courier){
        Response response = doPostRequest(authCourier, courier);
        return response.body().as(Courier.class);
    }

    @Step("Авторизация курьера Response")
    public Response authCourierResponse(Courier courier){
        Response response = doPostRequest(authCourier, courier);
        return response;
    }

    @Step("Удаление курьера")
    public void deleteCourier(int id) {
        doDeleteRequest(id);
    }
}
