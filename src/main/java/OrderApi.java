import io.restassured.response.Response;

public class OrderApi extends BaseHttpClient{

    public final String createOrder = "/api/v1/orders";

    public final String getOrderList = "/api/v1/orders";

    private Order order;

    public Order createOrder(Order order){
        Response response = doPostRequest(createOrder, order);
        return response.body().as(Order.class);
    }

    public Response getOrderList() {
        Response response = doGetRequest(getOrderList);
        return response;
    }
}
