package com.martianpay.developer;

import com.google.gson.annotations.SerializedName;

/** Response returned when a manual webhook retry has been queued. */
public class WebhookRetryResponse {
    @SerializedName("message")
    private String message;

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
