import io.restassured.response.Response;


public class CourierApi extends BaseHttpClient {

    public final String createCourier = "/api/v1/courier";

    public final String authCourier = "/api/v1/courier/login";


    public Courier createCourier(Courier courier) {
        Response response = doPostRequest(createCourier, courier);
        return response.body().as(Courier.class);
    }

    public Courier authCourier(Courier courier){
        Response response = doPostRequest(authCourier, courier);
        return response.body().as(Courier.class);
    }

    public void deleteCourier(int id) {
        doDeleteRequest(id);
    }
}
