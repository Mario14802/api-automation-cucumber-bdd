package models.subscriptions.initiate;

import com.fasterxml.jackson.annotation.JsonProperty;

public class SubscriptionsInitiateResponse {

    @JsonProperty("message")
    private String message;
    @JsonProperty ("success")
    private String success;
    @JsonProperty("errorCode")
    private String errorCode;
}
