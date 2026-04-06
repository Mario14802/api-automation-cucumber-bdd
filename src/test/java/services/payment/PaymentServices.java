package services.payment;

import io.restassured.response.Response;
import models.payment.PaymentRequest;
import utils.RequestBuilder;
//import org.apache.http.client.methods.RequestBuilder;

public class PaymentServices {

    private static final String CREATE_PAYMENT  = "/api/Payments/webhook/paymob";
    private static final String GET_PAYMENT_BY_ID  = "/api/Payments/callback/paymob";
    private static final String GET_ALL_PAYMENTS = "/api/payment/status/{orderId}";

    public Response makePayment(PaymentRequest request) {
        return RequestBuilder.getRequest()
                .body(request)            // attach payment payload
                .log().all()              // log request details
                .post(CREATE_PAYMENT)        // send POST request
                .then()
                .log().all()              // log response details
                .extract().response();    // return Response object
        // Implement the logic to send a payment request to the PAYMENT_URL
        // and return the response as a PaymentResponse object
    }

    public Response getPayment (PaymentRequest request)
    {
        return RequestBuilder.getRequest()
                .body(request)            // attach payment payload
                .log().all()              // log request details
                .post(GET_PAYMENT_BY_ID)        // send POST request
                .then()
                .log().all()              // log response details
                .extract().response();    // return Response object
    }







}
