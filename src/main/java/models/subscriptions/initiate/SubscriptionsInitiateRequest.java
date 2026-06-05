package models.subscriptions.initiate;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SubscriptionsInitiateRequest {

    @JsonProperty("planId")
    private String planId;
    @JsonProperty("paymentMethod")
    private String paymentMethod;
    @JsonProperty("promoCode")
    private String promoCode;

    public SubscriptionsInitiateRequest(String planId, String paymentMethod) {
        this.planId = planId;
        this.paymentMethod = paymentMethod;
    }

}



