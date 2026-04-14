package services.payment;

import context.ScenarioContext;
import io.restassured.http.Method;
import io.restassured.response.Response;
import models.payment.PaymentRequest;
import utils.RequestBuilder;
//import org.apache.http.client.methods.RequestBuilder;
import services.BaseServices;

public class PaymentServices extends BaseServices {

    private static final String CREATE_PAYMENT  = "/api/Payments/webhook/paymob";
    private static final String GET_PAYMENT_BY_ID  = "/api/Payments/callback/paymob";
    private static final String GET_ALL_PAYMENTS = "/api/payment/status/{orderId}";

    // Constructor that matches BaseServices
    public PaymentServices(ScenarioContext context) {
        super(context);
    }


    public Response makePayment(PaymentRequest request)
    {
        return sendRequest(Method.POST, CREATE_PAYMENT, request,false) ;
    }

    public Response getPayment (PaymentRequest request)
    {
        return sendRequest(Method.POST, GET_PAYMENT_BY_ID, request,false) ;

    }







}
