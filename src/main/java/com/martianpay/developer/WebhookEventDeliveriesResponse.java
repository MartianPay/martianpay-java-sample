package com.martianpay.developer;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/** Webhook delivery attempts for an event across all endpoints. */
public class WebhookEventDeliveriesResponse {
    @SerializedName("deliveries")
    private List<WebhookDelivery> deliveries;

    public List<WebhookDelivery> getDeliveries() { return deliveries; }
    public void setDeliveries(List<WebhookDelivery> deliveries) { this.deliveries = deliveries; }
}
